import java.time.LocalDate;
import java.util.ArrayList;

public class RegularOrder extends Order {

    public RegularOrder(String name, Address deliveryAddress, ArrayList<Item> orderItems, Customer customer, PaymentType paymentType, LocalDate orderDate) {
        super(name, deliveryAddress, orderItems, customer, paymentType, orderDate);
    }

    @Override
    public double calculateTotalPrice() {
        double totalPrice = 0;

        for (Item item : super.getOrderItems()) {
            totalPrice += item.getPrice();
        }

        return totalPrice;
    }


}
