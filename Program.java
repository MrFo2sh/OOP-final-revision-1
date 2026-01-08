import java.util.ArrayList;

public class Program {
    public static void main(String[] args) {
        ArrayList<Animal> animals = new ArrayList<>();
        ArrayList<Pred> preditors = new ArrayList<>();
        ArrayList<Prey> preys = new ArrayList<>();

        animals.add(new Rabbit("Bunny"));
        animals.add(new Snake("Slither"));
        animals.add(new Dog("Buddy"));
        animals.add(new Lion("Simba"));
        animals.add(new Rabbit("Fluffy"));
        animals.add(new Snake("Python"));
        animals.add(new Dog("Max"));
        animals.add(new Lion("Leo"));
        animals.add(new Rabbit("Cotton"));
        animals.add(new Snake("Cobra"));

        //player fired a shot
        for(Animal a : animals){
            if(a instanceof Prey) ((Prey)a).escape();
            if(a instanceof Pred) ((Pred)a).attack();
        }


        for(Animal a : animals){
            if(a instanceof Pred) preditors.add((Pred)a);
        }

        for(Animal a : animals){
            if(a instanceof Prey) preys.add((Prey)a);
        }
        
    }
}
