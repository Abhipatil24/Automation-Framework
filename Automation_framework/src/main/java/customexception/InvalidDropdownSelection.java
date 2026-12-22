package customexception;

public class InvalidDropdownSelection extends RuntimeException {
    public InvalidDropdownSelection(String message){
        super(message);

    }

}
