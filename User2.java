import java.util.ArrayList;
import java.util.Collections;

public class User2 implements Comparable<User2> {
    int id;
    String name;


    User2(int id, String name){
        this.id = id;
        this.name = name;
    }


    @Override
    public boolean equals(Object obj) {

        if(obj == null) return false;
        if(this == obj) return true;

        if(!(obj instanceof User2)) return false;


        User2 u2 = (User2) obj;

        return this.id == u2.id;
    }

    @Override
    public String toString() {
        return "User2{id=" + id + ", name='" + name + "'}";
    }

    public static void main(String[] args) {
        
        User2 u1 =  new User2(1, "Mohamed");
        User2 u2 =  new User2(2, "Mohamed");
        User2 u3 =  new User2(3, "Mohamed");


        ArrayList<User2> users = new ArrayList<>();

        users.add(u2);
        users.add(u3);
        users.add(u1);


        users.contains(u1);


        // User2 u0 =  new User2(1, "");


        // String str1 = "HellO World";
        // String str2 = "hello world";


        System.out.println(users);


        Collections.sort(users);

        System.out.println(users);


        // users.remove(u0);

        // System.out.println(users.indexOf(u0));

    }


    @Override
    public int compareTo(User2 u2 ) {

        if(id > u2.id)
            return 1;
        else if(id< u2.id) 
            return -1;
        else return 0;
    }
}



class Mobile{

}