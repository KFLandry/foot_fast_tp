import org.junit.jupiter.api.Test;

public class TestFoodFast {

    @Test
    void testdeliveryPlanner() {

        System.out.println("Testing deliveryPlanner method");
        assert FoodFastUtils.deliveryPlanner(1).equals("1");
        assert FoodFastUtils.deliveryPlanner(3).equals("Fizz");
        assert FoodFastUtils.deliveryPlanner(5).equals("Buzz");
    }

    @Test
    void testIsLeapYear() {
        System.out.println("Testing isLeapYear method");
        assert FoodFastUtils.isLeapYear(2020);
        assert !FoodFastUtils.isLeapYear(2019);
    }

}
