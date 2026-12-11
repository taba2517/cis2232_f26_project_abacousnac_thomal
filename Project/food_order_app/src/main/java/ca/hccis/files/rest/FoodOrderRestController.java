package ca.hccis.files.rest;

import ca.hccis.files.entity.FoodOrder;
import ca.hccis.files.repository.FoodOrderRepository;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

/**
 * Provides REST API endpoints for managing food orders.
 *
 * Supports retrieving all orders, retrieving an individual order,
 * adding new orders, and deleting existing orders.
 *
 * All food order endpoints require JWT authentication.
 *
 * @author Naija Cuisines Development Team
 * @since 2026
 */
@RestController
@RequestMapping("/api/food-orders")
@SecurityRequirement(name = "bearerAuth")
public class FoodOrderRestController {

    private final FoodOrderRepository foodOrderRepository;

    /**
     * Constructs the FoodOrderRestController.
     *
     * @param foodOrderRepository repository used to manage food orders
     */
    public FoodOrderRestController(
            FoodOrderRepository foodOrderRepository) {

        this.foodOrderRepository = foodOrderRepository;
    }

    /**
     * Retrieves all food orders.
     *
     * @return a list containing all food orders
     */
    @GetMapping
    public List<FoodOrder> getAllFoodOrders() {

        return foodOrderRepository.findAll();
    }

    /**
     * Retrieves a food order using its ID.
     *
     * @param id identifier of the requested food order
     * @return the food order with HTTP 200,
     *         or HTTP 404 if the order does not exist
     */
    @GetMapping("/{id}")
    public ResponseEntity<FoodOrder> getFoodOrderById(
            @PathVariable int id) {

        return foodOrderRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Adds a new food order to the database.
     *
     * Calculates the total cost using the meal price,
     * quantity, and delivery fee before saving the order.
     *
     * @param foodOrder food order information received from the request
     * @return the saved food order with HTTP 201 Created
     */
    @PostMapping
    public ResponseEntity<FoodOrder> addFoodOrder(
            @Valid @RequestBody FoodOrder foodOrder) {

        BigDecimal mealTotal = foodOrder.getPricePerMeal()
                .multiply(BigDecimal.valueOf(foodOrder.getQuantity()));

        BigDecimal deliveryFee = foodOrder.getDeliveryFee();

        foodOrder.setTotalCost(mealTotal.add(deliveryFee));

        FoodOrder savedOrder = foodOrderRepository.save(foodOrder);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
    }

    /**
     * Handles validation errors when invalid food order data is submitted.
     *
     * @param exception exception containing the validation errors
     * @return HTTP 400 Bad Request with an appropriate error message
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        String errorMessage = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .findFirst()
                .orElse("Invalid food order data.");

        return ResponseEntity.badRequest().body(errorMessage);
    }

    /**
     * Deletes an existing food order using its ID.
     *
     * @param id identifier of the food order to delete
     * @return HTTP 204 No Content if deleted,
     *         or HTTP 404 if the order does not exist
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoodOrder(
            @PathVariable int id) {

        if (!foodOrderRepository.existsById(id)) {

            return ResponseEntity.notFound().build();
        }

        foodOrderRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
