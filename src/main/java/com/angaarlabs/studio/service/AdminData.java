package com.angaarlabs.studio.service;

import com.angaarlabs.studio.model.Admin;
import com.angaarlabs.studio.repository.AdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminData implements CommandLineRunner {
    private final AdminRepository admins;
    private final PasswordEncoder encoder;
    public AdminData(AdminRepository admins, PasswordEncoder encoder) { this.admins = admins; this.encoder = encoder; }
    @Override public void run(String... args) {
        String username = System.getenv().getOrDefault("ADMIN_USERNAME", "admin");
        if (admins.findByUsername(username).isEmpty()) {
            String password = System.getenv().getOrDefault("ADMIN_PASSWORD", "change-me-now");
            admins.save(new Admin(username, encoder.encode(password), "ADMIN"));
        }
    }
}
