package com.angaarlabs.studio.service;

import com.angaarlabs.studio.model.CaseStudy;
import com.angaarlabs.studio.model.Service;
import com.angaarlabs.studio.repository.CaseStudyRepository;
import com.angaarlabs.studio.repository.ServiceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StudioData implements CommandLineRunner {
    private final CaseStudyRepository studies;
    private final ServiceRepository services;
    public StudioData(CaseStudyRepository studies, ServiceRepository services) { this.studies = studies; this.services = services; }

    @Override public void run(String... args) {
        if (studies.count() == 0) {
            studies.save(new CaseStudy("noor-studio", "A quieter kind of luxury", "A digital flagship for a new generation of mindful living.", "Brand & digital", "Noor House", "2025", "https://images.unsplash.com/photo-1600210492486-724fe5c67fb0?auto=format&fit=crop&w=1500&q=85", "Noor House needed a digital home that could make a considered, tactile collection feel warm and effortless online.", "We paired a restrained editorial system with rich product photography and a flexible commerce foundation. The result gives each object room to speak, while keeping the journey clear from discovery to checkout.", true));
            studies.save(new CaseStudy("goodside", "Good things grow here", "Making everyday wellness feel a little more human.", "Digital product", "Goodside", "2024", "https://images.unsplash.com/photo-1540555700478-4be289fbecef?auto=format&fit=crop&w=1500&q=85", "Goodside's growing community needed one place to find trusted guidance, build habits and feel supported.", "We designed a bright, mobile-first experience that turns expert content into small, practical rituals. A modular content system helps the team keep the experience fresh.", true));
            studies.save(new CaseStudy("form-and-field", "Built for the long run", "A new online home for an independent architecture practice.", "Web development", "Form & Field", "2024", "https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?auto=format&fit=crop&w=1500&q=85", "A portfolio full of thoughtful work was getting lost in a dated site that was difficult to maintain.", "We built an image-led portfolio with a custom case study system and a simple editor, so the studio can tell the story behind every space.", false));
        }
        if (services.count() == 0) {
            services.save(new Service("strategy-direction", "Strategy & direction", "Research, workshops, product thinking, and a clear path forward. We’ll help you find the right problem before rushing to the answer.", 1));
            services.save(new Service("brand-identity", "Brand & identity", "Positioning, naming, visual identity, and a flexible design system that gives your team the tools to show up consistently.", 2));
            services.save(new Service("websites-products", "Websites & digital products", "Web design, development, content systems, and digital products shaped around real people and real outcomes.", 3));
            services.save(new Service("care-growth", "Care & growth", "Ongoing improvements, thoughtful maintenance, and a creative partner who stays curious long after launch day.", 4));
        }
    }
}
