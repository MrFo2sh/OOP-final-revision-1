import java.util.ArrayList;
import java.util.Scanner;

public class Revision{

    static ArrayList<User> users = new ArrayList<User>();
    static ArrayList<Student> students = new ArrayList<Student>();


    public static void main(String[] args) {


        users.add(new Student(1, 20, "Alice", "STU001", "alice_user", "pass123"));
        users.add(new Student(2, 22, "Bob", "STU002", "bob_user", "pass456"));
        users.add(new Student(3, 19, "Charlie", "STU003", "charlie_user", "pass789"));

        users.add(new Teacher(4, 35, "Dr. Smith", "TCH001", "smith_user", "teach123"));
        users.add(new Teacher(5, 42, "Prof. Johnson", "TCH002", "johnson_user", "teach456"));
        users.add(new Teacher(6, 38, "Ms. Davis", "TCH003", "davis_user", "teach789"));

        users.add(new Employee(7, 28, "John Doe", "EMP001", "john_user", "emp123"));
        users.add(new Employee(8, 31, "Jane Williams", "EMP002", "jane_user", "emp456"));
        users.add(new Employee(9, 45, "Mike Brown", "EMP003", "mike_user", "emp789"));


        for(User u : users)
            if(u instanceof Student)
                students.add((Student)u);


    }

    static User login(String username, String password){

        System.out.println(username + "," + password);
        for(User s : users)
        {
            System.out.println(s.username + " , " + s.password);
            if(s.username.equals(username) && s.password.equals(password))
                return s;
        }

        return null;
    }
}