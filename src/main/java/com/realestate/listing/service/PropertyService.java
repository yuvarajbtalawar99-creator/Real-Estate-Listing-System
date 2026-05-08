package com.realestate.listing.service;

import com.realestate.listing.model.Property;
import org.springframework.data.domain.Page;

public interface PropertyService {

    Property addProperty(Property property);

    Page<Property> getProperties(String bhk, String location, Double minPrice, Double maxPrice,
                                 int page, int size, String sortBy, String direction);
}
