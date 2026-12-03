package com.angaarlabs.studio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "studio_service")
public class Service {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank @Size(max = 140) @Column(nullable = false, unique = true) private String slug;
    @NotBlank @Size(max = 180) @Column(nullable = false) private String title;
    @NotBlank @Size(max = 700) @Column(nullable = false, length = 700) private String summary;
    @Column(nullable = false) private int displayOrder;
    @Column(nullable = false) private boolean active = true;

    public Service() {}
    public Service(String slug, String title, String summary, int displayOrder) {
        this.slug = slug; this.title = title; this.summary = summary; this.displayOrder = displayOrder; this.active = true;
    }
    public Long getId() { return id; }
    public String getSlug() { return slug; }
    public String getTitle() { return title; }
    public String getSummary() { return summary; }
    public int getDisplayOrder() { return displayOrder; }
    public boolean isActive() { return active; }
    public void setSlug(String value) { slug = value; }
    public void setTitle(String value) { title = value; }
    public void setSummary(String value) { summary = value; }
    public void setDisplayOrder(int value) { displayOrder = value; }
    public void setActive(boolean value) { active = value; }
}
