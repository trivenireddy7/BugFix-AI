package com.bugfixai.api.entity;
import jakarta.persistence.*; import java.time.Instant;
@Entity public class ErrorAnalysis { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @ManyToOne(optional=false) public User user; @Column(length=500) public String title; @Lob public String errorText; @Enumerated(EnumType.STRING) public AnalysisStatus status=AnalysisStatus.UPLOADED; public String originalFileName; public Instant createdAt=Instant.now(); public Instant updatedAt=Instant.now(); }
