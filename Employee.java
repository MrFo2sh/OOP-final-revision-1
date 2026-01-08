public class Employee extends User {
    double salary;
    boolean isActive;

    public Employee(int id, int age, String name, String phone, String username, String password){
        super(id, age, name, phone, username, password);
    }

}
