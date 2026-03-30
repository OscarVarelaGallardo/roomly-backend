package com.roomly.app.properties.controller;

import com.roomly.app.properties.dto.CreatePropertyRequest;
import com.roomly.app.properties.dto.PageResponse;
import com.roomly.app.properties.dto.PropertyResponse;
import com.roomly.app.properties.model.Property;
import com.roomly.app.properties.service.PropertyService;
import com.roomly.app.users.model.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;

    @PostMapping
    public PropertyResponse createProperty(@Valid @RequestBody CreatePropertyRequest request, Authentication authentication) {

        User user = (User) authentication.getPrincipal();
        return  propertyService.createProperty(request, user);
    }



    @GetMapping
    public PageResponse<PropertyResponse> getAllProperties(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            Pageable pageable
    ) {
        return propertyService.getAllProperties(city, minPrice, maxPrice,pageable);
    }

    @GetMapping("/{id}")
    public PropertyResponse getById(@PathVariable Long id) {
        return propertyService.getById(id);
    }

    @PutMapping("/{id}")
    public PropertyResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CreatePropertyRequest request,
            Authentication authentication
    ) {
        User user = (User) authentication.getPrincipal();
        return propertyService.update(id, request, user.getId());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id,
            Authentication authentication
    ) {
        User user = (User) authentication.getPrincipal();
        propertyService.delete(id, user.getId());

        return ResponseEntity.noContent().build(); // 204
    }
}

