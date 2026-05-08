package com.realestate.listing;

import com.realestate.listing.model.Property;
import com.realestate.listing.repository.PropertyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RealEstateApplication {

    public static void main(String[] args) {
        SpringApplication.run(RealEstateApplication.class, args);
    }

    @Bean
    CommandLineRunner loadSampleData(PropertyRepository propertyRepository) {
        return args -> {
            if (propertyRepository.count() > 0) {
                return;
            }

            propertyRepository.save(new Property("Lake View Apartment", "2 BHK", "Bengaluru", 6500000.00,
                    1180, "Ready-to-move apartment near metro station with balcony and covered parking.",
                    "https://images.unsplash.com/photo-1560185008-b033106af5c3?auto=format&fit=crop&w=900&q=80"));
            propertyRepository.save(new Property("Green Residency Villa", "3 BHK", "Chennai", 12500000.00,
                    2100, "Independent villa in a gated community with garden space and modular kitchen.",
                    "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?auto=format&fit=crop&w=900&q=80"));
            propertyRepository.save(new Property("City Center Studio", "1 BHK", "Hyderabad", 3800000.00,
                    640, "Compact home close to IT parks, ideal for working professionals.",
                    "https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?auto=format&fit=crop&w=900&q=80"));
            propertyRepository.save(new Property("Palm Heights", "4 BHK", "Mumbai", 28000000.00,
                    3050, "Premium sea-facing property with clubhouse, pool, and security.",
                    "https://images.unsplash.com/photo-1600607687920-4e2a09cf159d?auto=format&fit=crop&w=900&q=80"));
            propertyRepository.save(new Property("Sunrise Homes", "2 BHK", "Pune", 7200000.00,
                    1250, "Family apartment with school, hospital, and shopping access nearby.",
                    "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?auto=format&fit=crop&w=900&q=80"));
            propertyRepository.save(new Property("Urban Nest", "3 BHK", "Bengaluru", 9800000.00,
                    1680, "Spacious flat in a quiet residential area with gym and play zone.",
                    "https://images.unsplash.com/photo-1600566753190-17f0baa2a6c3?auto=format&fit=crop&w=900&q=80"));
        };
    }
}
