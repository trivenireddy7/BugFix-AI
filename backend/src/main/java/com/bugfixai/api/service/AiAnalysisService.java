package com.bugfixai.api.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.Map;

@Service public class AiAnalysisService {
  public record Outcome(String detected,String cause,String explanation,String solution,String code,String docs){}
  private final String apiKey, baseUrl; private final ObjectMapper json;
  public AiAnalysisService(@Value("${app.ai-api-key:}") String apiKey, @Value("${app.ai-base-url:https://api.openai.com/v1}") String baseUrl, ObjectMapper json){this.apiKey=apiKey;this.baseUrl=baseUrl;this.json=json;}
  public Outcome analyze(String input){ if(!apiKey.isBlank()) try{return remote(input);}catch(Exception ignored){} return local(input); }
  private Outcome remote(String input) throws Exception {
    String prompt="Analyze this software error. Return ONLY JSON with keys detected,cause,explanation,solution,code,docs. Be concise; docs must be an official URL. Error:\n"+input.substring(0,Math.min(input.length(),12000));
    Map<String,Object> body=Map.of("model","gpt-4o-mini","messages",new Object[]{Map.of("role","system","content","You are a careful debugging assistant."),Map.of("role","user","content",prompt)},"response_format",Map.of("type","json_object"));
    JsonNode response=RestClient.create(baseUrl).post().uri("/chat/completions").contentType(MediaType.APPLICATION_JSON).header("Authorization","Bearer "+apiKey).body(body).retrieve().body(JsonNode.class);
    JsonNode value=json.readTree(response.path("choices").get(0).path("message").path("content").asText());
    return new Outcome(value.path("detected").asText(),value.path("cause").asText(),value.path("explanation").asText(),value.path("solution").asText(),value.path("code").asText(),value.path("docs").asText());
  }
  private Outcome local(String input){String lower=input.toLowerCase(); if(lower.contains("nullpointerexception")||lower.contains("cannot read properties of null")) return new Outcome("Null reference error","A value is null or undefined when the code tries to use it.","Your program expected an object, but that object was never created or returned.","Validate the value at the failing line and initialize it before dereferencing it.","if (value == null) { throw new IllegalStateException(\"value is required\"); }\nvalue.process();","https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/NullPointerException.html"); if(lower.contains("modulenotfound")||lower.contains("cannot find module")) return new Outcome("Missing module or dependency","The runtime cannot resolve an imported package.","The dependency is absent, installed in a different environment, or imported using the wrong path.","Install the package, check its name and ensure you run the project in the intended environment.","npm install <package-name>\n# or verify the relative import path","https://docs.npmjs.com/cli/v10/commands/npm-install"); return new Outcome("Runtime or compilation error","The submitted trace needs investigation around its first application stack-frame.","Read the first error message and follow the first stack-frame belonging to your source, rather than framework internals.","Confirm input types, configuration and the code at that line. Re-run with a minimal reproduction.","// Add a focused guard near the failing operation\nif (!input) { throw new Error('Expected input'); }","https://stackoverflow.com/help/minimal-reproducible-example");} }
