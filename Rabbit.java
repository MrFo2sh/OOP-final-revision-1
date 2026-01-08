public class Rabbit extends Animal implements Prey{

    Rabbit(String name) {
        super(name);
    }

    @Override
    void eats() {
        System.out.println("Rabbit is eating");
    }

    @Override
    public void escape() {
        System.out.println("Rabbit is escaping");
    }
    
}
