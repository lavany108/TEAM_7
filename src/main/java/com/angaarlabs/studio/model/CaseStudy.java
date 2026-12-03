package com.angaarlabs.studio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class CaseStudy {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Size(max=140) @Column(nullable=false, unique=true) private String slug;
    @NotBlank @Size(max=180) @Column(nullable=false) private String title;
    @NotBlank @Size(max=1200) @Column(nullable=false, length=1200) private String summary;
    @NotBlank @Size(max=100) @Column(nullable=false) private String category;
    private String clientName;
    @Column(name="project_year") private String year;
    private String coverImage;
    @Column(length=4000) private String challenge;
    @Column(length=4000) private String solution;
    private boolean featured;

    public CaseStudy() {}
    public CaseStudy(String slug, String title, String summary, String category, String clientName, String year, String coverImage, String challenge, String solution, boolean featured) {
        this.slug=slug; this.title=title; this.summary=summary; this.category=category; this.clientName=clientName; this.year=year; this.coverImage=coverImage; this.challenge=challenge; this.solution=solution; this.featured=featured;
    }
    public Long getId(){return id;} public String getSlug(){return slug;} public String getTitle(){return title;} public String getSummary(){return summary;} public String getCategory(){return category;} public String getClientName(){return clientName;} public String getYear(){return year;} public String getCoverImage(){return coverImage;} public String getChallenge(){return challenge;} public String getSolution(){return solution;} public boolean isFeatured(){return featured;}
    public void setSlug(String v){slug=v;} public void setTitle(String v){title=v;} public void setSummary(String v){summary=v;} public void setCategory(String v){category=v;} public void setClientName(String v){clientName=v;} public void setYear(String v){year=v;} public void setCoverImage(String v){coverImage=v;} public void setChallenge(String v){challenge=v;} public void setSolution(String v){solution=v;} public void setFeatured(boolean v){featured=v;}
}
