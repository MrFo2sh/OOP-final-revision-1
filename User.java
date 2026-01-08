public class User {
    private String useranme; //at least 6 chars, cannot have special chars
    private String password; // must have special char length 8 chars at least 1 digit
    private int age;//cannot be less than 0


    User(int age, String username, String password) throws InvalidUsernameException, InvalidPasswordException, InvalidAgeException{
        this.setAge(age);
        this.setUseranme(username);
        this.setPassword(password);
    }

    public String getUseranme() {
        return useranme;
    }

    public void setUseranme(String useranme) throws InvalidUsernameException {
        if (useranme != null && useranme.length() >= 6 && useranme.matches("[a-zA-Z0-9]+")) {
            this.useranme = useranme;
        } else {
            throw new InvalidUsernameException();
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) throws InvalidPasswordException {
        if (password != null && password.length() >= 8 && 
            password.matches(".*[!@#$%^&*(),.?\":{}|<>].*") && 
            password.matches(".*\\d.*")) {
            this.password = password;
        } else {
            throw new InvalidPasswordException();
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws InvalidAgeException {
        if (age >= 0) {
            this.age = age;
        } else {
            throw new InvalidAgeException();
        }
    }

    @Override
    public String toString() {
        return "User{" +
            "username='" + useranme + '\'' +
            "password='" + password + '\'' +
            ", age=" + age +
            '}';
    }

}


class InvalidUsernameException extends Exception{
    InvalidUsernameException(){
        super("Username must be at least 6 characters and contain no special characters");
    }
}


class InvalidPasswordException extends Exception{
    InvalidPasswordException(){
        super("Password must be at least 8 characters, contain at least 1 digit and 1 special character");
    }
}


class InvalidAgeException extends Exception{
    InvalidAgeException(){
        super("Age cannot be less than 0");
    }
}
