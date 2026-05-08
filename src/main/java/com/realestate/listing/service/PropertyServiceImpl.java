package com.realestate.listing.service;

import com.realestate.listing.exception.BadRequestException;
import com.realestate.listing.model.Property;
import com.realestate.listing.repository.PropertyRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class PropertyServiceImpl implements PropertyService {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "title", "bhk", "location", "price", "areaSqFt");

    private final PropertyRepository propertyRepository;

    public PropertyServiceImpl(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    @Override
    public Property addProperty(Property property) {
        validateProperty(property);
        return propertyRepository.save(property);
    }

    @Override
    public Page<Property> getProperties(String bhk, String location, Double minPrice, Double maxPrice,
                                        int page, int size, String sortBy, String direction) {
        if (minPrice != null && maxPrice != null && minPrice > maxPrice) {
            throw new BadRequestException("Minimum price cannot be greater than maximum price.");
        }
        if (page < 0) {
            throw new BadRequestException("Page number cannot be negative.");
        }
        if (size < 1 || size > 50) {
            throw new BadRequestException("Page size must be between 1 and 50.");
        }
        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new BadRequestException("Invalid sort field: " + sortBy);
        }

        Sort.Direction sortDirection = "desc".equalsIgnoreCase(direction) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));

        return propertyRepository.findByFilters(
                normalize(bhk),
                normalize(location),
                minPrice,
                maxPrice,
                pageable
        );
    }

    private void validateProperty(Property property) {
        if (property.getTitle() == null || property.getTitle().isBlank()) {
            throw new BadRequestException("Property title is required.");
        }
        if (property.getBhk() == null || property.getBhk().isBlank()) {
            throw new BadRequestException("BHK type is required.");
        }
        if (property.getLocation() == null || property.getLocation().isBlank()) {
            throw new BadRequestException("Location is required.");
        }
        if (property.getPrice() == null || property.getPrice() <= 0) {
            throw new BadRequestException("Price must be greater than zero.");
        }
        if (property.getAreaSqFt() == null || property.getAreaSqFt() <= 0) {
            throw new BadRequestException("Area must be greater than zero.");
        }
    }

    private String normalize(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
