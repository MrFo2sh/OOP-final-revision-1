public class Snake extends Animal implements Pred, Prey  {

    Snake(String name) {
        super(name);
    }

    @Override
    void eats() {
        System.out.println("Snake is eating");
    }

    @Override
    public void escape() {
        System.out.println("Snake is escaping");
    }

    @Override
    public void attack() {
        System.out.println("Snake is attacking");
    }
    
}
