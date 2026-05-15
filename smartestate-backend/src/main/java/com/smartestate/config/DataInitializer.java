package com.smartestate.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.smartestate.model.Property;
import com.smartestate.model.Role;
import com.smartestate.model.User;
import com.smartestate.repository.PropertyRepository;
import com.smartestate.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
            PropertyRepository propertyRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedProperties();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) {
            return;
        }
        userRepository.save(User.builder()
                .fullName("Admin Smart")
                .email("admin@smartestate.com")
                .password(passwordEncoder.encode("admin123"))
                .role(Role.ADMIN)
                .build());
        userRepository.save(User.builder()
                .fullName("Demo User")
                .email("user@smartestate.com")
                .password(passwordEncoder.encode("user123"))
                .role(Role.USER)
                .build());
    }

    private void seedProperties() {
        if (propertyRepository.count() > 0) {
            return;
        }
        String img = "https://picsum.photos/seed/se-%d/800/600";
        propertyRepository.saveAll(List.of(
                Property.builder()
                        .title("Skyline Penthouse with Terrace")
                        .slug("skyline-penthouse-terrace")
                        .price(1_250_000d)
                        .currency("EUR")
                        .bedrooms(3)
                        .bathrooms(2)
                        .areaSqm(142d)
                        .address("12 Rue des Lilas")
                        .district("Centre-Ville")
                        .city("Paris")
                        .country("France")
                        .lat(48.8566)
                        .lng(2.3522)
                        .images(List.of(img.formatted(1), img.formatted(2)))
                        .listingType("sale")
                        .propertyType("apartment")
                        .features(List.of("Terrace", "Parking", "Elevator"))
                        .description("Bright top-floor apartment with panoramic views and premium finishes.")
                        .yearBuilt(2019)
                        .energyRating("A")
                        .build(),
                Property.builder()
                        .title("Family House with Garden")
                        .slug("family-house-garden")
                        .price(689_000d)
                        .currency("EUR")
                        .bedrooms(4)
                        .bathrooms(3)
                        .areaSqm(185d)
                        .address("8 Avenue des Chênes")
                        .district("Quartier Nord")
                        .city("Lyon")
                        .country("France")
                        .lat(45.764)
                        .lng(4.8357)
                        .images(List.of(img.formatted(3)))
                        .listingType("sale")
                        .propertyType("house")
                        .features(List.of("Garden", "Garage", "Fireplace"))
                        .description("Spacious family home near schools and parks with a mature garden.")
                        .yearBuilt(2012)
                        .energyRating("B")
                        .build(),
                Property.builder()
                        .title("Modern Loft near Transit")
                        .slug("modern-loft-transit")
                        .price(1_850d)
                        .currency("EUR")
                        .bedrooms(2)
                        .bathrooms(1)
                        .areaSqm(78d)
                        .address("22 Quai du Commerce")
                        .district("Rive Gauche")
                        .city("Bordeaux")
                        .country("France")
                        .lat(44.8378)
                        .lng(-0.5792)
                        .images(List.of(img.formatted(4)))
                        .listingType("rent")
                        .propertyType("apartment")
                        .features(List.of("Balcony", "Fiber"))
                        .description("Industrial-chic loft with high ceilings, steps from tram.")
                        .yearBuilt(2021)
                        .energyRating("A")
                        .build(),
                Property.builder()
                        .title("Seaside Villa in Tunis")
                        .slug("seaside-villa-tunis")
                        .price(420_000d)
                        .currency("TND")
                        .bedrooms(5)
                        .bathrooms(4)
                        .areaSqm(260d)
                        .address("Route de la Marsa")
                        .district("La Marsa")
                        .city("Tunis")
                        .country("Tunisia")
                        .lat(36.8865)
                        .lng(10.3275)
                        .images(List.of(img.formatted(5), img.formatted(6)))
                        .listingType("sale")
                        .propertyType("house")
                        .features(List.of("Pool", "Sea view", "Security"))
                        .description("Elegant villa with pool and sea view in a quiet residential area.")
                        .yearBuilt(2018)
                        .energyRating("B")
                        .build()));
    }
}
