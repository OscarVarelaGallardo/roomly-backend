package com.roomly.app.properties.repository;

import com.roomly.app.properties.model.Property;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PropertyRepository extends JpaRepository<Property, Long> ,JpaSpecificationExecutor<Property> {
}
