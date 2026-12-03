package com.angaarlabs.studio;

import com.angaarlabs.studio.model.CaseStudy;
import com.angaarlabs.studio.model.Inquiry;
import com.angaarlabs.studio.repository.AdminRepository;
import com.angaarlabs.studio.repository.CaseStudyRepository;
import com.angaarlabs.studio.repository.ServiceRepository;
import com.angaarlabs.studio.repository.InquiryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:angaar-flow-test;DB_CLOSE_DELAY=-1",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.thymeleaf.cache=false"
})
class StudioFlowTests {
    @Autowired MockMvc mvc;
    @Autowired CaseStudyRepository studies;
    @Autowired InquiryRepository inquiries;
    @Autowired ServiceRepository serviceRepository;
    @Autowired AdminRepository adminRepository;

    @BeforeEach void ensureSampleProject() {
        if (studies.count() == 0) {
            studies.save(new CaseStudy("sample-studio", "Good things grow here", "A test portfolio case study.",
                "Digital product", "Sample Studio", "2026", "", "A challenge.", "A solution.", true));
        }
    }

    @Test void publicPagesRenderAndCaseStudiesOpen() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk()).andExpect(content().string(containsString("Make room")));
        mvc.perform(get("/services")).andExpect(status().isOk()).andExpect(content().string(containsString("Brand &amp; identity")));
        mvc.perform(get("/about")).andExpect(status().isOk());
        mvc.perform(get("/work")).andExpect(status().isOk()).andExpect(content().string(containsString("Good things grow here")));
        mvc.perform(get("/work").param("category", "Digital product")).andExpect(status().isOk()).andExpect(content().string(containsString("Good things grow here")));
        mvc.perform(get("/work").param("q", "Goodside")).andExpect(status().isOk()).andExpect(content().string(containsString("Good things grow here"))).andExpect(content().string(org.hamcrest.Matchers.not(containsString("Built for the long run"))));
        mvc.perform(get("/work/goodside")).andExpect(status().isOk()).andExpect(content().string(containsString("The starting point")));
        mvc.perform(get("/contact")).andExpect(status().isOk()).andExpect(content().string(containsString("Send your note")));
    }

    @Test void inquiriesValidateAndPersist() throws Exception {
        long before = inquiries.count();
        mvc.perform(post("/api/inquiries").with(csrf())
                .param("name", "").param("email", "not-an-email")
                .param("projectType", "Website").param("message", "short"))
            .andExpect(status().isOk()).andExpect(view().name("contact"));
        org.junit.jupiter.api.Assertions.assertEquals(before, inquiries.count());

        mvc.perform(post("/api/inquiries").with(csrf())
                .param("name", "Evaluation Visitor").param("email", "visitor@example.com")
                .param("company", "Evaluation Co").param("projectType", "Website")
                .param("message", "We need a responsive portfolio site for our studio."))
            .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/contact#inquiry-form"));
        org.junit.jupiter.api.Assertions.assertEquals(before + 1, inquiries.count());
    }


    @Test void adminCanTrackInquiryStatus() throws Exception {
        Inquiry inquiry = new Inquiry();
        inquiry.setName("Status Visitor"); inquiry.setEmail("status@example.com");
        inquiry.setProjectType("Website"); inquiry.setMessage("Please help us refresh our studio website.");
        inquiry = inquiries.save(inquiry);
        Long id = inquiry.getId();
        org.junit.jupiter.api.Assertions.assertEquals(Inquiry.Status.NEW, inquiry.getStatus());

        mvc.perform(post("/admin/inquiries/{id}/status", id).with(user("admin").roles("ADMIN")).with(csrf())
                .param("status", "IN_PROGRESS"))
            .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/admin#inquiries"));
        org.junit.jupiter.api.Assertions.assertEquals(Inquiry.Status.IN_PROGRESS, inquiries.findById(id).orElseThrow().getStatus());
        mvc.perform(get("/admin").with(user("admin").roles("ADMIN")))
            .andExpect(status().isOk()).andExpect(content().string(containsString("IN PROGRESS")));
    }

    @Test void adminIsProtectedAndCanCreateCaseStudy() throws Exception {
        org.junit.jupiter.api.Assertions.assertTrue(adminRepository.findByUsername("admin").isPresent());
        org.junit.jupiter.api.Assertions.assertEquals(4, serviceRepository.findByActiveTrueOrderByDisplayOrderAsc().size());
        mvc.perform(get("/admin")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("http://localhost/admin/login"));
        long before = studies.count();
        mvc.perform(post("/api/admin/case-studies").with(user("admin").roles("ADMIN")).with(csrf())
                .param("title", "Evaluation Project").param("summary", "A validated project created during the evaluation flow.")
                .param("category", "Digital product").param("clientName", "Evaluation Co")
                .param("year", "2026").param("featured", "true"))
            .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/admin"));
        org.junit.jupiter.api.Assertions.assertEquals(before + 1, studies.count());
        org.junit.jupiter.api.Assertions.assertTrue(studies.findBySlug("evaluation-project").isPresent());
    }
}
