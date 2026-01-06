import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;


public class Order {
    private String id = UUID.randomUUID().toString();

    public Order(OrderStatus status, Map<Dish, Integer> dishes, Customer customer, LocalDateTime orderDate) {
        this.status = status;
        this.dishes = dishes;
        this.customer = customer;
        this.orderDate = orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Map<Dish, Integer> getDishes() {
        return dishes;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public String getId() {
        return id;
    }

    private OrderStatus status;
    private Map<Dish, Integer> dishes;
    private Customer customer;
    private LocalDateTime orderDate;
    public BigDecimal calculateTotalPrice(){
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<Dish, Integer> entry : dishes.entrySet()) {
            Dish dish = entry.getKey();
            Integer quantity = entry.getValue();
            total = total.add(dish.getPrice().multiply(BigDecimal.valueOf(quantity)));
        }
        return total;
    }
}
