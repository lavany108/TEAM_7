package com.angaarlabs.studio.controller;

import com.angaarlabs.studio.model.CaseStudy;
import com.angaarlabs.studio.repository.CaseStudyRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CaseStudyAdminController {
    private final CaseStudyRepository studies;

    public CaseStudyAdminController(CaseStudyRepository studies) {
        this.studies = studies;
    }

    @PostMapping("/api/admin/case-studies")
    public String save(@Valid @ModelAttribute("study") CaseStudy study,
                       BindingResult errors,
                       RedirectAttributes flash) {
        if (study.getSlug() == null || study.getSlug().isBlank()) {
            study.setSlug(study.getTitle() == null ? "" : study.getTitle().toLowerCase()
                .replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", ""));
        } else {
            study.setSlug(study.getSlug().toLowerCase().trim()
                .replaceAll("[^a-z0-9-]+", "-").replaceAll("-+", "-").replaceAll("^-|-$", ""));
        }

        if (!study.getSlug().isBlank()) {
            studies.findBySlug(study.getSlug()).ifPresent(existing -> {
                if (!existing.getId().equals(study.getId())) {
                    errors.rejectValue("slug", "duplicate", "A project with this slug already exists.");
                }
            });
        }
        if (study.getSlug().isBlank()) errors.rejectValue("slug", "blank", "Enter a project title that can create a slug.");
        if (errors.hasErrors()) return "admin/case-study-form";

        studies.save(study);
        flash.addFlashAttribute("saved", true);
        return "redirect:/admin";
    }
}
