public class Lion extends Animal  implements Pred{
    
    Lion(String name) {
        super(name);
    }

    void eats(){
        System.out.println("Lion is eating");
    }

    @Override
    public void attack() {
        System.out.println("Lion is attacking!");
    }
}
