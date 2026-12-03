package com.angaarlabs.studio.controller;

import com.angaarlabs.studio.model.CaseStudy;
import com.angaarlabs.studio.model.Service;
import com.angaarlabs.studio.repository.ServiceRepository;
import com.angaarlabs.studio.repository.CaseStudyRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@Controller
public class SiteController {
    private final CaseStudyRepository studies;
    private final ServiceRepository services;
    public SiteController(CaseStudyRepository studies, ServiceRepository services){this.studies=studies;this.services=services;}
    @ModelAttribute("categories") public List<String> categories(){return studies.findAll().stream().map(CaseStudy::getCategory).distinct().sorted().toList();}
    @GetMapping("/") public String home(Model model){model.addAttribute("featured",studies.findByFeaturedTrueOrderByIdDesc()); return "home";}
    @GetMapping("/services") public String services(Model model){model.addAttribute("services", services.findByActiveTrueOrderByDisplayOrderAsc()); return "services";}
    @GetMapping("/about") public String about(){return "about";}
    @GetMapping("/work") public String work(@RequestParam(required=false) String category, @RequestParam(required=false) String q, Model model){
        var all=studies.findAllByOrderByIdDesc();
        if(category!=null&&!category.isBlank()) all=all.stream().filter(s->s.getCategory().equals(category)).collect(Collectors.toList());
        if(q!=null&&!q.isBlank()) {
            String term=q.trim().toLowerCase(Locale.ROOT);
            all=all.stream().filter(s -> contains(s.getTitle(),term) || contains(s.getSummary(),term) || contains(s.getClientName(),term) || contains(s.getCategory(),term)).collect(Collectors.toList());
        }
        model.addAttribute("studies",all); model.addAttribute("activeCategory",category==null?"":category); model.addAttribute("query",q==null?"":q.trim()); return "work";
    }
    private boolean contains(String value,String term){return value!=null&&value.toLowerCase(Locale.ROOT).contains(term);}
    @GetMapping("/work/{slug}") public String caseStudy(@PathVariable String slug, Model model){
        CaseStudy study=studies.findBySlug(slug).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND));
        model.addAttribute("study",study); return "case-study";
    }
    @GetMapping("/contact") public String contact(Model model){model.addAttribute("inquiry",new com.angaarlabs.studio.model.Inquiry()); return "contact";}
}
