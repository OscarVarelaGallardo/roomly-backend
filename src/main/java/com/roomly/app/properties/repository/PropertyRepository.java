package com.roomly.app.properties.repository;

import com.roomly.app.properties.model.Property;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyRepository extends JpaRepository<Property, Long> {
}
