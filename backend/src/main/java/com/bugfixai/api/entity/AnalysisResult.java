package com.bugfixai.api.entity;
import jakarta.persistence.*;
@Entity public class AnalysisResult { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @OneToOne(optional=false) public ErrorAnalysis analysis; @Lob public String errorDetected; @Lob public String rootCause; @Lob public String explanation; @Lob public String suggestedSolution; @Lob public String codeFix; @Lob public String documentationLinks; }
