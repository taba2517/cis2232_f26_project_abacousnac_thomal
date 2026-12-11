package ca.hccis.files;

import ca.hccis.files.entity.FoodOrder;
import ca.hccis.files.repository.FoodOrderRepository;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Handles the web requests related to food order management.
 *
 * Provides functionality to display, search, add, edit,
 * and delete food orders.
 *
 * @author Naija Cuisines Development Team
 * @since 2026
 */
@Controller
public class FoodOrderController {
    private final FoodOrderRepository foodOrderRepository;

    /**
     * Constructs the FoodOrderController.
     *
     * @param foodOrderRepository repository used to manage food orders
     */
    public FoodOrderController(
            FoodOrderRepository foodOrderRepository) {

        this.foodOrderRepository = foodOrderRepository;
    }

    /**
     * Displays all food orders or searches orders by customer name.
     *
     * @param customerName optional customer name used for searching
     * @param model model used to pass order information to the view
     * @return the food orders page
     */
    @GetMapping("/orders")
    public String listOrders(
            @RequestParam(required = false) String customerName,
            Model model) {

        List<FoodOrder> orders;

        if (customerName == null || customerName.isBlank()) {

            orders = foodOrderRepository.findAll();

        } else {

            orders = foodOrderRepository
                    .findByCustomerNameContainingIgnoreCase(
                            customerName.trim());
        }

        model.addAttribute("orders", orders);
        model.addAttribute("customerName", customerName);

        return "food-orders";
    }

    /**
     * Displays the form for adding a new food order.
     *
     * @param model model used to provide a new food order
     * @return the food order form page
     */
    @GetMapping("/orders/new")
    public String showAddOrderForm(Model model) {

        model.addAttribute("foodOrder", new FoodOrder());

        return "food-order-form";
    }

    /**
     * Validates and saves a new or updated food order.
     *
     * Calculates the total cost using the meal price,
     * quantity, and delivery fee.
     *
     * Rejects orders with future order dates.
     *
     * @param foodOrder food order submitted through the form
     * @param bindingResult contains validation errors
     * @param model model used to return form information
     * @return the food order form if validation fails,
     *         otherwise redirects to the orders page
     */
    @PostMapping("/orders/save")
    public String saveOrder(
            @Valid FoodOrder foodOrder,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {

            model.addAttribute("foodOrder", foodOrder);

            return "food-order-form";
        }

        if (foodOrder.getOrderDate() != null
                && foodOrder.getOrderDate().isAfter(LocalDate.now())) {

            bindingResult.rejectValue(
                    "orderDate",
                    "futureDate",
                    "Order date cannot be in the future."
            );

            model.addAttribute("foodOrder", foodOrder);

            return "food-order-form";
        }

        BigDecimal mealTotal = foodOrder.getPricePerMeal()
                .multiply(BigDecimal.valueOf(foodOrder.getQuantity()));

        BigDecimal deliveryFee = foodOrder.getDeliveryFee();

        foodOrder.setTotalCost(mealTotal.add(deliveryFee));

        foodOrderRepository.save(foodOrder);

        return "redirect:/orders";
    }

    /**
     * Displays the form for editing an existing food order.
     *
     * @param id identifier of the food order to edit
     * @param model model used to provide the selected food order
     * @return the food order form or redirects if the order is not found
     */
    @GetMapping("/orders/edit/{id}")
    public String showEditOrderForm(
            @PathVariable int id,
            Model model) {

        FoodOrder foodOrder = foodOrderRepository
                .findById(id)
                .orElse(null);

        if (foodOrder == null) {

            return "redirect:/orders";
        }

        model.addAttribute("foodOrder", foodOrder);

        return "food-order-form";
    }

    /**
     * Deletes an existing food order.
     *
     * @param id identifier of the food order to delete
     * @return redirects to the food orders page
     */
    @PostMapping("/orders/delete/{id}")
    public String deleteOrder(@PathVariable int id) {

        foodOrderRepository.deleteById(id);

        return "redirect:/orders";
    }
}
