package com.bugfixai.api.entity;
import jakarta.persistence.*;
@Entity public class UploadedFile { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @ManyToOne(optional=false) public ErrorAnalysis analysis; public String originalName; public String contentType; public Long sizeBytes; }
