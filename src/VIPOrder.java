import java.time.LocalDate;
import java.util.ArrayList;

public class VIPOrder extends Order {

    public VIPOrder(String name, Address deliveryAddress, ArrayList<Item> orderItems, Customer customer, PaymentType paymentType, LocalDate orderDate) {
        super(name, deliveryAddress, orderItems, customer, paymentType, orderDate);
    }

    @Override
    public double calculateTotalPrice() {
        if (super.getCustomerType() != CustomerType.VIP){
            throw new IllegalArgumentException("You can't create a VIP order.");
        }

        double totalPrice = 0;

        for (Item item : super.getOrderItems()) {
            totalPrice += item.getPrice();
        }

        if (getCustomer().getCustomerDiscount() == null) {
            return totalPrice;
        }

        double discount = getCustomer().getCustomerDiscount().getDiscountPercent();
        System.out.println("As a VIP customer, you had a discount ! Enjoy your : " + getCustomer().getCustomerDiscount().getDiscountName() + " of " + discount + " %");
        return Math.round(totalPrice * (1 - discount / 100.0) * 100.0) / 100.0;
    }


}
