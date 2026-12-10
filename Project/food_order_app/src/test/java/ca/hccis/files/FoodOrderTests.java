package ca.hccis.files;

import ca.hccis.files.entity.FoodOrder;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class FoodOrderTests {
    @Test
    void testFoodOrderCreation() {
        FoodOrder order = new FoodOrder();
        assertNotNull(order);
    }


    @Test
    void testCustomerName() {
        FoodOrder order = new FoodOrder();
        order.setCustomerName("Alex Thompson");
        assertEquals("Alex Thompson", order.getCustomerName());
    }


    @Test
    void testFoodOrderQuantity() {
        FoodOrder order = new FoodOrder();
        order.setQuantity(3);
        assertEquals(3, order.getQuantity());
    }


    @Test
    void testFoodOrderTotalCost() {
        FoodOrder order = new FoodOrder();
        BigDecimal pricePerMeal = new BigDecimal("17.50");
        BigDecimal deliveryFee = new BigDecimal("5.00");
        order.setPricePerMeal(pricePerMeal);
        order.setQuantity(2);
        order.setDeliveryFee(deliveryFee);
        BigDecimal expectedTotal = new BigDecimal("40.00");
        BigDecimal actualTotal = order.getPricePerMeal()
                .multiply(BigDecimal.valueOf(order.getQuantity()))
                .add(order.getDeliveryFee());
        assertEquals(0, expectedTotal.compareTo(actualTotal));
    }

    @Test
    void testPickupOrderTotalCost() {

        FoodOrder order = new FoodOrder();

        order.setPricePerMeal(new BigDecimal("15.00"));
        order.setQuantity(2);
        order.setDeliveryFee(new BigDecimal("0.00"));

        BigDecimal expectedTotal = new BigDecimal("30.00");

        BigDecimal actualTotal = order.getPricePerMeal()
                .multiply(BigDecimal.valueOf(order.getQuantity()))
                .add(order.getDeliveryFee());

        assertEquals(0, expectedTotal.compareTo(actualTotal));
    }

    @Test
    void testDeliveryOrderTotalCost() {

        FoodOrder order = new FoodOrder();

        order.setPricePerMeal(new BigDecimal("20.00"));
        order.setQuantity(3);
        order.setDeliveryFee(new BigDecimal("5.00"));

        BigDecimal expectedTotal = new BigDecimal("65.00");

        BigDecimal actualTotal = order.getPricePerMeal()
                .multiply(BigDecimal.valueOf(order.getQuantity()))
                .add(order.getDeliveryFee());

        assertEquals(0, expectedTotal.compareTo(actualTotal));
    }

}
