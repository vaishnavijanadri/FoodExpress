
package com.fooddelivery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fooddelivery.entity.FoodOrder;
import com.fooddelivery.entity.User;

import java.util.List;

public interface OrderRepository extends JpaRepository<FoodOrder, Long> {

    List<FoodOrder> findByUser(User user);

}
