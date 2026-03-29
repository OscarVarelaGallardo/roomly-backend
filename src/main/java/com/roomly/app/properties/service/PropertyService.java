package com.roomly.app.properties.service;

import com.roomly.app.exceptions.ForbiddenException;
import com.roomly.app.exceptions.ResourceNotFoundException;
import com.roomly.app.properties.dto.CreatePropertyRequest;
import com.roomly.app.properties.dto.PropertyResponse;
import com.roomly.app.properties.model.Property;
import com.roomly.app.properties.repository.PropertyRepository;
import com.roomly.app.users.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PropertyService {

    private final PropertyRepository propertyRepository;

    public PropertyResponse createProperty(CreatePropertyRequest request, User user) {

        Property property = new Property();
        property.setTitle(request.getTitle());
        property.setDescription(request.getDescription());
        property.setCity(request.getCity());
        property.setPrice(request.getPrice());
        property.setUser(user);
        Property saved = propertyRepository.save(property);

        return new PropertyResponse(
                saved.getId(),
                saved.getTitle(),
                saved.getCity(),
                saved.getPrice()
        );
    }

    public List<PropertyResponse> getAllProperties() {
        return propertyRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();

    }


    public PropertyResponse getById(Long id) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));
        return mapToResponse(property);
    }

    public PropertyResponse update(Long id, CreatePropertyRequest request, Long userId) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        if (!property.getUser().getId().equals(userId)) {
            throw new ForbiddenException("You cannot update this property");
        }

        property.setTitle(request.getTitle());
        property.setDescription(request.getDescription());
        property.setCity(request.getCity());
        property.setPrice(request.getPrice());

        return mapToResponse(propertyRepository.save(property));
    }
    public void delete(Long id, Long userId) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        if (!property.getUser().getId().equals(userId)) {
            throw new ForbiddenException("You cannot delete this property");
        }

        propertyRepository.delete(property);
    }

    private PropertyResponse mapToResponse(Property property) {
        return new PropertyResponse(
                property.getId(),
                property.getTitle(),
                property.getCity(),
                property.getPrice()
        );
    }


    private Property mapToEntity(CreatePropertyRequest request, Long userId) {
        Property property = new Property();
        property.setTitle(request.getTitle());
        property.setDescription(request.getDescription());
        property.setCity(request.getCity());
        property.setPrice(request.getPrice());
        property.setUser(User.builder().id(userId).build());
        return property;
    }


}
