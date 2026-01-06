import Exception.OrderPreparationException;

import java.util.Random;

public class Restaurant {

    public void  prepare(Order order) throws OrderPreparationException {
        Logger.getInstance().log("Restaurant preparing order: " + order.getId());
        // Implementation for preparing the ordert
        boolean randomFailure = new Random().nextInt(5) != 0;
        if (!randomFailure) {
            Logger.getInstance().log("Restaurant failed to prepare order: " + order.getId());
            throw new OrderPreparationException("Random failure during order preparation");
        }
        System.out.println("Preparing order with ID: " + order.getId());
        Logger.getInstance().log("Restaurant finished preparing order: " + order.getId());
    }
}
