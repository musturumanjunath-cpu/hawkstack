package com.hawkstack.app.repository;

import com.hawkstack.app.entity.Details;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetailsRepository extends JpaRepository<Details, Long> {
}