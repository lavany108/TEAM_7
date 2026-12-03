package com.angaarlabs.studio.repository;

import com.angaarlabs.studio.model.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceRepository extends JpaRepository<Service, Long> {
    List<Service> findByActiveTrueOrderByDisplayOrderAsc();
}
