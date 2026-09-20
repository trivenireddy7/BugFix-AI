package com.bugfixai.api.dto;
import com.bugfixai.api.entity.*; import java.time.Instant;
public record AnalysisResponse(Long id,String title,AnalysisStatus status,String rootCauseSummary,Instant createdAt,Instant updatedAt,Result result){ public record Result(String errorDetected,String rootCause,String explanation,String suggestedSolution,String codeFix,String documentationLinks){} }
