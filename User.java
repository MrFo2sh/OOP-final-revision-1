public class User{
    int id, age;
    String name, phone, username, password;




    public User(int id, int age, String name, String phone,String username,String password){
        this.id = id;
        this.age = age;
        this.name = name;
        this.phone = phone;
        this.username = username;
        this.password = password;
    }

    

    @Override
    public String toString() {
        return "User{" +
               "id=" + id +
               ", age=" + age +
               ", name='" + name + '\'' +
               ", phone='" + phone + '\'' +
               ", username='" + username + '\'' +
               ", password='" + password + '\'' +
               '}';
    }
}