public class Dog extends Animal implements Pred, Prey {

    Dog(String name) {
        super(name);
    }

    @Override
    void eats() {
        System.out.println("Dog is eating");
    }

    @Override
    public void escape() {
        System.out.println("Dog is escaping");
    }

    @Override
    public void attack() {
        System.out.println("Dog is attacking");
    }
    
}
