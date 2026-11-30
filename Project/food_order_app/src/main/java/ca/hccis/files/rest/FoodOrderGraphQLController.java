package ca.hccis.files.rest;

import ca.hccis.files.entity.FoodOrder;
import ca.hccis.files.repository.FoodOrderRepository;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
public class FoodOrderGraphQLController {
    private final FoodOrderRepository foodOrderRepository;

    public FoodOrderGraphQLController(
            FoodOrderRepository foodOrderRepository) {
        this.foodOrderRepository = foodOrderRepository;
    }

    @QueryMapping
    public List<FoodOrder> getAllFoodOrders() {
        return foodOrderRepository.findAll();
    }

    @QueryMapping
    public FoodOrder getFoodOrderById(@Argument Integer id) {
        return foodOrderRepository.findById(id).orElse(null);
    }

    @MutationMapping
    public FoodOrder addFoodOrder(
            @Argument FoodOrderInput foodOrder) {
        FoodOrder newOrder = new FoodOrder();
        newOrder.setCustomerName(foodOrder.customerName());
        newOrder.setPhoneNumber(foodOrder.phoneNumber());
        newOrder.setMealName(foodOrder.mealName());
        newOrder.setQuantity(foodOrder.quantity());
        newOrder.setPricePerMeal(
                BigDecimal.valueOf(foodOrder.pricePerMeal()));
        newOrder.setOrderType(foodOrder.orderType());
        newOrder.setDeliveryFee(
                BigDecimal.valueOf(foodOrder.deliveryFee()));
        newOrder.setOrderDate(LocalDate.parse(foodOrder.orderDate()));
        BigDecimal mealTotal = newOrder.getPricePerMeal()
                .multiply(BigDecimal.valueOf(newOrder.getQuantity()));
        newOrder.setTotalCost(mealTotal.add(newOrder.getDeliveryFee()));
        return foodOrderRepository.save(newOrder);
    }

    public record FoodOrderInput(
            String customerName,
            String phoneNumber,
            String mealName,
            Integer quantity,
            Double pricePerMeal,
            String orderType,
            Double deliveryFee,
            String orderDate
    ) {}
}
