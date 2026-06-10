import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Item> order1 = new ArrayList<>();
        Item item1 = new Item("Table",820);
        Item item3 = new Item("Vacuum",5000);
        Item item4 = new Item("TV",6400);


        System.out.println("Test for item price : " + item1.getPrice());
        System.out.println("---------------------------------------------------------------------------");

        order1.add(item1);
        order1.add(new Item("Sofa", 1200));
        order1.add(item4);
        order1.add(new Item("Coffee Machine", 700));
        order1.add(new Item("Bed", 1400));


        ArrayList<Item> order2 = new ArrayList<>();
        Item item2 = new Item("Chair",300) ;
        order2.add(item2);
        order2.add(new Item("Lamp", 180));
        order2.add(new Item("TV", 6400));
        order2.add(new Item("Mirror", 260));
        order2.add(item3);


        Address address1 = new Address(6,"Rue du brank","Nice","France") ;
        Discount discount10 = new Discount("Summer Discount",10);
        Customer customer1 = new Customer("Jack","Brond","jack@gmail.com",address1,CustomerType.REGULAR,discount10);
        RegularOrder regular1 = new RegularOrder("Jack",address1,order1,customer1,PaymentType.CHECK, LocalDate.now());

        for (Item item : order1){
            System.out.println(item);
        }

        System.out.println("---------------------------------------------------------------------------");

        System.out.println("Test for regular order customer type : " + regular1.getCustomerType());
        System.out.println(regular1);

        System.out.println("---------------------------------------------------------------------------");

        Discount discount20 = new Discount("Birthday Discount",20);
        Customer customer2 = new Customer("Lili","Blarch","lili@gmail.com",address1,CustomerType.VIP,discount20);
        VIPOrder vip1 = new VIPOrder("Lili",address1,order2,customer2,PaymentType.CASH,LocalDate.of(2026,5,26));

        for (Item item : order2){
            System.out.println(item);
        }
        System.out.println("---------------------------------------------------------------------------");

        System.out.println(vip1);

        System.out.println("----------------------------Test for discount----------------------------------");

        Customer customer3 = new Customer("Lola","June","lola@gmail.com",address1,CustomerType.VIP,discount10);
        VIPOrder vip3 = new VIPOrder("Lola",address1,order1,customer3,PaymentType.CASH,LocalDate.of(2026,6,26));

        Customer customer4 = new Customer("Vince","June","lola@gmail.com",address1,CustomerType.VIP,null);
        VIPOrder vip4 = new VIPOrder("Vince",address1,order1,customer4,PaymentType.CASH,LocalDate.of(2026,6,26));


        System.out.println("-----------------------Test for favorite items-----------------------------");

        System.out.println(customer1.getFavoriteItems());
        customer1.addFavoriteItems(item1);
        customer1.removeFavoriteItems(item2);
        customer1.addFavoriteItems(item3);
        customer1.removeFavoriteItems(item4);
        System.out.println(customer1.getFavoriteItems());



        System.out.println("----------------------------Test for gift----------------------------------");

        System.out.println(customer1.getFirstname());
        System.out.println(customer1.getFavoriteItems());
        customer1.takeGift();
        System.out.println(customer1.getGift());
        customer1.takeGift();


        System.out.println("----------------------------Test for error----------------------------------");

        Customer customer5 = new Customer("Brandon","Blarch","Brandon@gmail.com",address1,CustomerType.REGULAR,discount20);
        VIPOrder vip2 = new VIPOrder("Brandon",address1,order2,customer5,PaymentType.CASH,LocalDate.of(2026,5,26));

        for (Item item : order2){
            System.out.println(item);
        }

        System.out.println(vip2);
    }
}