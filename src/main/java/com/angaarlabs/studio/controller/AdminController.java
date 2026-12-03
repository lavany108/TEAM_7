package com.angaarlabs.studio.controller;

import com.angaarlabs.studio.model.CaseStudy;
import com.angaarlabs.studio.model.Inquiry;
import com.angaarlabs.studio.repository.CaseStudyRepository;
import com.angaarlabs.studio.repository.InquiryRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final CaseStudyRepository studies; private final InquiryRepository inquiries;
    public AdminController(CaseStudyRepository studies, InquiryRepository inquiries){this.studies=studies;this.inquiries=inquiries;}
    @GetMapping("/login") public String login(){return "admin/login";}
    @GetMapping public String dashboard(Model model){model.addAttribute("studies",studies.findAllByOrderByIdDesc());model.addAttribute("inquiries",inquiries.findAll(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC,"submittedAt")));return "admin/dashboard";}
    @GetMapping("/case-studies/new") public String newStudy(Model model){model.addAttribute("study",new CaseStudy());return "admin/case-study-form";}
    @GetMapping("/case-studies/{id}/edit") public String editStudy(@PathVariable Long id,Model model){model.addAttribute("study",studies.findById(id).orElseThrow());return "admin/case-study-form";}
    @PostMapping("/case-studies/{id}/delete") public String delete(@PathVariable Long id){studies.deleteById(id);return "redirect:/admin";}
    @PostMapping("/inquiries/{id}/status") public String updateInquiryStatus(@PathVariable Long id, @RequestParam Inquiry.Status status, RedirectAttributes flash){
        Inquiry inquiry=inquiries.findById(id).orElseThrow(); inquiry.setStatus(status); inquiries.save(inquiry); flash.addFlashAttribute("statusUpdated",true); return "redirect:/admin#inquiries";
    }
}
