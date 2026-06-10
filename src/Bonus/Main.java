package Bonus;

public class Main {
    public static void main(String[] args) {

        Spider spider = new Spider();
        spider.eat();

        Cat cat = new Cat("Choco");
        cat.play();
        cat.eat();

        Fish fish = new Fish("Bubule");
        fish.play();
        fish.walk();
        fish.eat();

    }
}
