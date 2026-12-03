package com.angaarlabs.studio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
public class Inquiry {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank @Size(max=100) private String name;
    @NotBlank @Email @Size(max=160) private String email;
    @Size(max=160) private String company;
    @NotBlank @Size(max=80) private String projectType;
    @NotBlank @Size(min=20,max=3000) private String message;
    private LocalDateTime submittedAt;
    @Enumerated(EnumType.STRING) private Status status = Status.NEW;
    public enum Status { NEW, IN_PROGRESS, REPLIED }
    public Inquiry() {}
    @PrePersist void onCreate(){submittedAt=LocalDateTime.now(); if(status==null)status=Status.NEW;}
    @PreUpdate void onUpdate(){if(status==null)status=Status.NEW;}
    public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;} public String getCompany(){return company;} public String getProjectType(){return projectType;} public String getMessage(){return message;} public LocalDateTime getSubmittedAt(){return submittedAt;} public Status getStatus(){return status==null?Status.NEW:status;}
    public void setName(String v){name=v;} public void setEmail(String v){email=v;} public void setCompany(String v){company=v;} public void setProjectType(String v){projectType=v;} public void setMessage(String v){message=v;} public void setStatus(Status v){status=v;}
}
