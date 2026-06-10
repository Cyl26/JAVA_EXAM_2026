package Bonus;

public class Fish extends Animal implements Pet {

    public String name;

    public Fish() {
    }

    public Fish(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public String setName() {
        return "";
    }

    @Override
    public void play() {
        System.out.println("The fish doesn't play");
    }

    @Override
    public void walk(){
        super.walk();
        System.out.println("A fish doesn't walk... He swims !");
    }

    @Override
    public void eat() {
        super.eat();
        System.out.println("The fish eats little things in the ocean");
    }


}
