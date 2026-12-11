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

/**
 * Handles GraphQL queries and mutations for food orders.
 *
 * Provides operations to retrieve food orders and add new orders.
 */
@Controller
public class FoodOrderGraphQLController {

    private final FoodOrderRepository foodOrderRepository;

    /**
     * Constructs the GraphQL controller with the required repository.
     *
     * @param foodOrderRepository repository used to access food orders
     */
    public FoodOrderGraphQLController(
            FoodOrderRepository foodOrderRepository) {
        this.foodOrderRepository = foodOrderRepository;
    }

    /**
     * Retrieves all food orders.
     *
     * @return a list of all food orders
     */
    @QueryMapping
    public List<FoodOrder> getAllFoodOrders() {
        return foodOrderRepository.findAll();
    }

    /**
     * Retrieves a food order using its ID.
     *
     * @param id the ID of the food order
     * @return the matching food order, or null if it does not exist
     */
    @QueryMapping
    public FoodOrder getFoodOrderById(@Argument Integer id) {
        return foodOrderRepository.findById(id).orElse(null);
    }

    /**
     * Creates and saves a new food order.
     *
     * @param foodOrder the input details for the new food order
     * @return the saved food order
     */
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

        newOrder.setOrderDate(
                LocalDate.parse(foodOrder.orderDate()));

        BigDecimal mealTotal = newOrder.getPricePerMeal()
                .multiply(BigDecimal.valueOf(newOrder.getQuantity()));

        newOrder.setTotalCost(
                mealTotal.add(newOrder.getDeliveryFee()));

        return foodOrderRepository.save(newOrder);
    }

    /**
     * Represents the input fields required to create a food order.
     *
     * @param customerName customer's name
     * @param phoneNumber customer's phone number
     * @param mealName name of the ordered meal
     * @param quantity quantity ordered
     * @param pricePerMeal price of one meal
     * @param orderType pickup or delivery
     * @param deliveryFee delivery fee
     * @param orderDate date of the order
     */
    public record FoodOrderInput(
            String customerName,
            String phoneNumber,
            String mealName,
            Integer quantity,
            Double pricePerMeal,
            String orderType,
            Double deliveryFee,
            String orderDate
    ) {
    }
}
