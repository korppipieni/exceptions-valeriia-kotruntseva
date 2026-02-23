public class MyCausedException extends Exception{
    public MyCausedException(String message, Throwable cause){
        super(message, cause);
    }
}
