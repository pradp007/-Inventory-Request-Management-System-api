package com.inventoryrequest.config;

import com.inventoryrequest.enums.Role;
import com.inventoryrequest.model.InventoryItem;
import com.inventoryrequest.model.User;
import com.inventoryrequest.repository.InventoryItemRepository;
import com.inventoryrequest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final InventoryItemRepository inventoryItemRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.saveAll(List.of(
                    User.builder()
                            .name("System Admin")
                            .email("admin@inventory.com")
                            .password(passwordEncoder.encode("Admin@123"))
                            .role(Role.ADMIN)
                            .build(),
                    User.builder()
                            .name("Staff Member")
                            .email("staff@inventory.com")
                            .password(passwordEncoder.encode("Staff@123"))
                            .role(Role.STAFF)
                            .build()
            ));
        }

        if (inventoryItemRepository.count() == 0) {
            inventoryItemRepository.saveAll(List.of(
                    InventoryItem.builder()
                            .name("Dell Latitude 5540 Laptop")
                            .category("IT Hardware")
                            .description("15.6-inch business laptop, 16GB RAM, 512GB SSD")
                            .availableQuantity(15)
                            .unit("units")
                            .build(),
                    InventoryItem.builder()
                            .name("Logitech MX Master 3S Mouse")
                            .category("Peripherals")
                            .description("Wireless ergonomic performance mouse")
                            .availableQuantity(30)
                            .unit("pieces")
                            .build(),
                    InventoryItem.builder()
                            .name("A4 Printing Paper Rim")
                            .category("Office Supplies")
                            .description("80 GSM high-bright multipurpose paper (500 sheets)")
                            .availableQuantity(50)
                            .unit("reams")
                            .build()
            ));
        }
    }
}
