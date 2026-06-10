package Bonus;

public abstract class Animal {
    protected int legs;

    protected Animal(int legs) {
        this.legs = legs;
    }

    public Animal() {
    }

    public void walk() {
        System.out.println("The animal walks");
    }

    public void eat() {
        System.out.println("The animal eats");
    }
}
