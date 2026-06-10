import java.util.ArrayList;

public class Customer implements Giftable {

    private static int idCounter = 100;

    private int id;
    private String firstname;
    private String lastname;
    private String email;
    private Address deliveryAddress;
    private CustomerType customerType;
    private Discount customerDiscount;
    private ArrayList<Item> favoriteItems;
    private Item gift;

    public Customer(String firstname, String lastname, String email, Address deliveryAddress, CustomerType customerType, Discount customerDiscount) {
        this.id = idCounter;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.deliveryAddress = deliveryAddress;
        this.customerType = customerType;
        this.customerDiscount = customerDiscount;
        this.favoriteItems = new ArrayList<>();

        idCounter++;
    }

    public int getId() {
        return id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Address getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(Address deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CustomerType customerType) {
        this.customerType = customerType;
    }

    public Discount getCustomerDiscount() {
        return customerDiscount;
    }

    public void setCustomerDiscount(Discount customerDiscount) {
        this.customerDiscount = customerDiscount;
    }

    public ArrayList<Item> getFavoriteItems() {
        return favoriteItems;
    }

    public void setFavoriteItems(ArrayList<Item> favoriteItems) {
        this.favoriteItems = favoriteItems;
    }

    public Item getGift() {
        return gift;
    }

    public void setGift(Item gift) {
        this.gift = gift;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id :" + id +
                ", firstname :'" + firstname + '\'' +
                ", lastname :'" + lastname + '\'' +
                ", email :'" + email + '\'' +
                ", deliveryAddress :" + deliveryAddress +
                ", customerType :" + customerType +
                ", customerDiscount :" + customerDiscount +
                ", favoriteItems :" + favoriteItems +
                ", gift :" + gift +
                '}';
    }

    public void addFavoriteItems(Item item) {

        boolean exists = false;

        for (Item favoriteItem : this.favoriteItems) {
            if (favoriteItem.getName().equals(item.getName())) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            this.favoriteItems.add(item);
            System.out.println(item + " was added to your favorite item list !");
        } else {
            System.out.println(item + " is already in your favorite item list !");
        }


    }

    /// I didn't succeed here it doesn't work
    public void removeFavoriteItems(Item item){

        for (Item favoriteItem : this.favoriteItems) {
            if (!favoriteItem.getName().equals(item.getName())) {
                System.out.println(item + " was not found in your favorite item list !");
                break;

            } else {
                this.getFavoriteItems().remove(item);
                System.out.println(item + " was removed to your favorite item list !");
            }
        }

    }

    @Override
    public void openGift() {
        System.out.println("Congratulations ! You got a new gift ! Enjoy your " + this.gift.getName() + " !");
    }

    @Override
    public void takeGift() {
        if (this.gift != null) {
            System.out.println(firstname + " already has a gift.");
            return;
        }

        Item randomGift =
                favoriteItems.get((int)(Math.random() * favoriteItems.size()));

        this.setGift(randomGift);

        openGift();
    }
}
