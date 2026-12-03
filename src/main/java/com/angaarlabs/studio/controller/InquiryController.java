package com.angaarlabs.studio.controller;

import com.angaarlabs.studio.model.Inquiry;
import com.angaarlabs.studio.repository.InquiryRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class InquiryController {
    private final InquiryRepository inquiries;
    public InquiryController(InquiryRepository inquiries){this.inquiries=inquiries;}
    @PostMapping("/api/inquiries") public String submit(@Valid @ModelAttribute("inquiry") Inquiry inquiry, BindingResult errors, Model model, RedirectAttributes flash){
        if(errors.hasErrors()){model.addAttribute("categories",java.util.List.of()); return "contact";}
        inquiries.save(inquiry); flash.addFlashAttribute("submitted",true); return "redirect:/contact#inquiry-form";
    }
}
