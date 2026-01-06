import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import Exception.OrderPreparationException;

public class DeliveryPlatform {
    private ConcurrentHashMap<String, Order> orders = new ConcurrentHashMap<>();

    public void placeOrder(Order order) {
        Logger.getInstance().log("Attempting to place order: " + order.getId());
        try {
            Restaurant restaurant = new Restaurant();
            restaurant.prepare(order);
            orders.put(order.getId(), order);
            Logger.getInstance().log("Order placed successfully: " + order.getId());
        } catch (OrderPreparationException e) {
            Logger.getInstance().log("Failed to place order " + order.getId() + ": " + e.getMessage());
            System.out.println("Failed to place order: " + e.getMessage());
        }
    }

    public Optional<Order> findOrderById(String orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }
    List<Order> findOrdersByCustomer(Customer customer){
        return orders.values().stream()
                .filter(order -> order.getCustomer().equals(customer))
                .toList();
    }
    List<Order> findOrdersByStatus(OrderStatus status){
        return orders.values().stream()
                .filter(order -> order.getStatus() == status)
                .toList();
    }
}
