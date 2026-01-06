import java.math.BigDecimal;

public class Dish {
    public String getName() {
        return name;
    }

    private String name;

    public Dish(String name, BigDecimal price, DishSize size) {
        this.name = name;
        this.price = price;
        this.size = size;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public DishSize getSize() {
        return size;
    }

    private BigDecimal price;
    private DishSize size;
}
