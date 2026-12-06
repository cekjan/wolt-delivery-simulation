package exception;

public class InvalidOrderException extends Exception{

    public InvalidOrderException(String poruka){
        super(poruka);
    }
}
