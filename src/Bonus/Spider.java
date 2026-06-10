package Bonus;

public class Spider extends Animal{

    protected Spider(int legs) {
        super(legs);
    }

    public Spider() {
    }

    public void eat(){
        super.eat();
        System.out.println("The spider eats other insects");
    }
}
