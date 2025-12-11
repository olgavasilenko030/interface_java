public class EmailValidator  implements Validator{
    String input;
    @Override
    public boolean isValid(String input) {
if(input.matches(".+@.+\\..+"))return true;
else return false;
    }
}
