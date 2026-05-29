package com.karthi.ecommerce730;

import com.karthi.ecommerce730.model.Product;
import com.karthi.ecommerce730.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class ProductSeeder implements CommandLineRunner {

    @Autowired
    ProductRepo productRepo;

    @Override
    public void run(String... args) throws Exception {

        if (productRepo.count() == 0) {

            List<Product> dummyData = new ArrayList<>(
                    List.of(

                            new Product(
                                    0,
                                    "iPhone 15",
                                    "Apple flagship smartphone with A16 Bionic chip",
                                    "Apple",
                                    new BigDecimal("79999"),
                                    "Mobiles",
                                    new Date(),
                                    true,
                                    25
                            ),

                            new Product(
                                    0,
                                    "Galaxy S24",
                                    "Samsung premium Android smartphone",
                                    "Samsung",
                                    new BigDecimal("74999"),
                                    "Mobiles",
                                    new Date(),
                                    true,
                                    18
                            ),

                            new Product(
                                    0,
                                    "MacBook Air M3",
                                    "Lightweight laptop with Apple M3 chip",
                                    "Apple",
                                    new BigDecimal("129999"),
                                    "Laptops",
                                    new Date(),
                                    true,
                                    10
                            ),

                            new Product(
                                    0,
                                    "Dell XPS 15",
                                    "High-performance Windows laptop",
                                    "Dell",
                                    new BigDecimal("145000"),
                                    "Laptops",
                                    new Date(),
                                    true,
                                    7
                            ),

                            new Product(
                                    0,
                                    "Sony WH-1000XM5",
                                    "Noise cancelling wireless headphones",
                                    "Sony",
                                    new BigDecimal("29999"),
                                    "Accessories",
                                    new Date(),
                                    true,
                                    40
                            ),

                            new Product(
                                    0,
                                    "Boat Rockerz 450",
                                    "Budget wireless headphones",
                                    "Boat",
                                    new BigDecimal("1999"),
                                    "Accessories",
                                    new Date(),
                                    true,
                                    60
                            ),

                            new Product(
                                    0,
                                    "iPad Air",
                                    "Apple tablet for productivity and entertainment",
                                    "Apple",
                                    new BigDecimal("59999"),
                                    "Tablets",
                                    new Date(),
                                    true,
                                    14
                            ),

                            new Product(
                                    0,
                                    "Logitech MX Master 3S",
                                    "Advanced wireless productivity mouse",
                                    "Logitech",
                                    new BigDecimal("9999"),
                                    "Accessories",
                                    new Date(),
                                    true,
                                    30
                            ),

                            new Product(
                                    0,
                                    "Asus ROG Strix",
                                    "Gaming laptop with RTX graphics",
                                    "Asus",
                                    new BigDecimal("165000"),
                                    "Gaming",
                                    new Date(),
                                    true,
                                    5
                            ),

                            new Product(
                                    0,
                                    "Canon EOS R50",
                                    "Mirrorless camera for creators",
                                    "Canon",
                                    new BigDecimal("68999"),
                                    "Cameras",
                                    new Date(),
                                    true,
                                    8
                            )
                    )
            );

            productRepo.saveAll(dummyData);

            System.out.println("Dummy products inserted successfully!");
        }else {
            System.out.println("Products are there in DB");
        }
    }
}
