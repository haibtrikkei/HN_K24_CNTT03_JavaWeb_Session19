package ra.demo.exception;

public class CategoryExistedException extends RuntimeException{
    public CategoryExistedException(String message){
        super(message);
    }
}
