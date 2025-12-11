public class PasswordValidator implements Validator{
String input;
    @Override
    public boolean isValid(String input) {
        if(input.length()>=8) return true;
        else return false;
    }
}
