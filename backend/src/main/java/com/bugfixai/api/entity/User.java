package com.bugfixai.api.entity;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="users") public class User { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(unique=true,nullable=false) public String githubId; public String login; public String name; public String avatarUrl; public String email; public Instant createdAt=Instant.now(); public Instant updatedAt=Instant.now(); }
