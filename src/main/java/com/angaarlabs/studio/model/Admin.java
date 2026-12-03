package com.angaarlabs.studio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "studio_admin")
public class Admin {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank @Size(max = 100) @Column(nullable = false, unique = true) private String username;
    @NotBlank @Column(nullable = false) private String passwordHash;
    @NotBlank @Column(nullable = false) private String role = "ADMIN";
    @Column(nullable = false) private boolean enabled = true;

    public Admin() {}
    public Admin(String username, String passwordHash, String role) {
        this.username = username; this.passwordHash = passwordHash; this.role = role; this.enabled = true;
    }
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getRole() { return role; }
    public boolean isEnabled() { return enabled; }
    public void setUsername(String value) { username = value; }
    public void setPasswordHash(String value) { passwordHash = value; }
    public void setRole(String value) { role = value; }
    public void setEnabled(boolean value) { enabled = value; }
}
