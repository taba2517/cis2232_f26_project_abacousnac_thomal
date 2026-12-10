package ca.hccis.files.repository;

import ca.hccis.files.entity.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoodOrderRepository
        extends JpaRepository<FoodOrder, Integer> {

    List<FoodOrder> findByCustomerNameContainingIgnoreCase(String customerName);
}
