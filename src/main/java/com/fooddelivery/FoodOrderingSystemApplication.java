
package com.fooddelivery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FoodOrderingSystemApplication {

    public static void main(String[] args) {

        SpringApplication.run(
            FoodOrderingSystemApplication.class, args
        );

        System.out.println("================================");
        System.out.println(" FOOD ORDERING SYSTEM STARTED ");
        System.out.println("================================");
    }
}
