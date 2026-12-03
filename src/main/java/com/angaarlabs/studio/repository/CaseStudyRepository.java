package com.angaarlabs.studio.repository;
import com.angaarlabs.studio.model.CaseStudy;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface CaseStudyRepository extends JpaRepository<CaseStudy,Long> {
    List<CaseStudy> findAllByOrderByIdDesc();
    List<CaseStudy> findByFeaturedTrueOrderByIdDesc();
    Optional<CaseStudy> findBySlug(String slug);
}
