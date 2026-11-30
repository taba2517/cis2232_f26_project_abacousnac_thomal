package ca.hccis.files.rest;

import ca.hccis.files.entity.FoodOrder;
import ca.hccis.files.repository.FoodOrderRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.bind.annotation.DeleteMapping;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/food-orders")
@SecurityRequirement(name = "bearerAuth")
public class FoodOrderRestController {

    private final FoodOrderRepository foodOrderRepository;

    public FoodOrderRestController(
            FoodOrderRepository foodOrderRepository) {
        this.foodOrderRepository = foodOrderRepository;
    }

    @GetMapping
    public List<FoodOrder> getAllFoodOrders() {
        return foodOrderRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodOrder> getFoodOrderById(
            @PathVariable int id) {
        return foodOrderRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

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