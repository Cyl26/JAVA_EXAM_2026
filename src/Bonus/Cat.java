package Bonus;

public class Cat extends Animal implements Pet{

    public String name;

    public Cat(String name) {
        this.name = name;
    }

    public Cat() {
    }

    public String getName() {
        return name;
    }

    @Override
    public String setName() {
        return "";
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void play(){
        System.out.println("The cat plays with mouses");
    }

    @Override
    public void eat() {
        super.eat();
        System.out.println("The cat eats mouses");
    }


}
