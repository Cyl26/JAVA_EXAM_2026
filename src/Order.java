import java.time.LocalDate;
import java.util.ArrayList;

public abstract class Order {

    private static int idCounter = 14200;

    private int id;
    private String name;
    private Address deliveryAddress;
    private ArrayList<Item> orderItems;
    private Customer customer;
    private CustomerType customerType;
    private double totalPrice;
    private PaymentType paymentType;
    private LocalDate orderDate;

    public Order(String name, Address deliveryAddress, ArrayList<Item> orderItems, Customer customer, PaymentType paymentType, LocalDate orderDate) {

        this.id = idCounter;
        this.name = name;
        this.deliveryAddress = deliveryAddress;
        this.orderItems = orderItems;
        this.customer = customer;
        this.customerType = getCustomer().getCustomerType();
        this.totalPrice = calculateTotalPrice();
        this.paymentType = paymentType;
        this.orderDate = orderDate;

        idCounter++;
        sayHello();
        printTotalPrice();
        updateFavoriteItems();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(Address deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public ArrayList<Item> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(ArrayList<Item> orderItems) {
        this.orderItems = orderItems;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CustomerType customerType) {
        this.customerType = customerType;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id :" + id +
                ", name :'" + name + '\'' +
                ", deliveryAddress :" + deliveryAddress +
                ", orderItems :" + orderItems +
                ", customer :" + customer +
                ", customerType :" + customerType +
                ", totalPrice :" + totalPrice +
                ", paymentType :" + paymentType +
                ", orderDate :" + orderDate +
                '}';
    }

    public abstract double calculateTotalPrice();

    public void sayHello() {
        System.out.println("Hello " + customer.getFirstname() + " !");
    }

    public void printTotalPrice() {

        double totalPrice = getTotalPrice();

        switch (paymentType) {
            case CASH:
                System.out.println("We received your order, please give " + totalPrice + " ₪ to the courier");
                break;
            case CHECK:
                System.out.println("We received your order, please write a check for this amount : " + totalPrice + " ₪ and give it to the courier");
                break;
            case CREDITCARD:
                System.out.println("We received your order. Your credit card was charged with " + totalPrice + " ₪, thanks for buying !");
                break;
            case OTHER:
                System.out.println("We received your order. Please prepare " + totalPrice + " ₪, thanks for buying !");
                break;
            default:
                System.out.println("The paiement method is not valid, you have to pay " + totalPrice + ", choose an another method.");
        }

    }

    public void updateFavoriteItems() {

        for (Item orderItem : orderItems) {

            boolean exists = false;

            for (Item item : customer.getFavoriteItems()) {
                if (item.getName().equals(orderItem.getName())) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                customer.getFavoriteItems().add(orderItem);
            }
        }
    }

}
