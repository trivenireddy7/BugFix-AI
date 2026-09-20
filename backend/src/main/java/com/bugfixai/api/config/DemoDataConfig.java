package com.bugfixai.api.config;

import com.bugfixai.api.entity.*;
import com.bugfixai.api.repository.*;
import com.bugfixai.api.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DemoDataConfig {
  @Bean CommandLineRunner demoData(UserService users, ErrorAnalysisRepository analyses, AnalysisResultRepository results) {
    return args -> {
      User user = users.demo();
      if (!analyses.findByUserIdOrderByCreatedAtDesc(user.id).isEmpty()) return;
      completed(analyses, results, user, "Null pointer in user registration", "A required user object was null.", "Validate the request payload before accessing user properties.", "if (user == null) throw new IllegalArgumentException(\"user is required\");");
      completed(analyses, results, user, "Cannot find module: express", "The Express dependency was not installed in this project.", "Install the dependency and verify the package name in package.json.", "npm install express");
      active(analyses, user, "Payment API timeout in production", AnalysisStatus.ANALYZING, "java.net.SocketTimeoutException: Read timed out");
      active(analyses, user, "Docker build fails on CI", AnalysisStatus.PROCESSING, "ERROR: failed to solve: process exited with code 1");
    };
  }
  private void completed(ErrorAnalysisRepository analyses, AnalysisResultRepository results, User user, String title, String cause, String solution, String code) {
    ErrorAnalysis analysis = new ErrorAnalysis(); analysis.user=user; analysis.title=title; analysis.errorText=cause; analysis.status=AnalysisStatus.COMPLETED; analysis=analyses.save(analysis);
    AnalysisResult result = new AnalysisResult(); result.analysis=analysis; result.errorDetected="Sample error analysis"; result.rootCause=cause; result.explanation="This sample analysis demonstrates the completed-result view."; result.suggestedSolution=solution; result.codeFix=code; result.documentationLinks="https://docs.oracle.com/en/java/"; results.save(result);
  }
  private void active(ErrorAnalysisRepository analyses, User user, String title, AnalysisStatus status, String error) {
    ErrorAnalysis analysis = new ErrorAnalysis(); analysis.user=user; analysis.title=title; analysis.errorText=error; analysis.status=status; analyses.save(analysis);
  }
}
