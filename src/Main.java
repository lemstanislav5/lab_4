import com.example.exceptions.*;


public class Main {
    public static void main(String[] args) {
        UserValidator validator = new UserValidator();
        UserValidator validator1 = new UserValidator();
        validator.checkAge(19);
        System.out.println(validator.test);
        validator.setTest(18);
        System.out.println(validator1.test);
        UserValidator.setTest(20);
        System.out.println(validator1.test);
        System.out.println(validator.test);
    }
}
