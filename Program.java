public class Program {
    public static void main(String[] args) {
        User u1;
        try {
            u1 = new User(-16, "aasdasdsad", "sasdasdasd@1");
        } catch (InvalidUsernameException  e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch (InvalidPasswordException  e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch ( InvalidAgeException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
     
    }
}
