package gymmanagement;
public class GymException extends Exception {

    private int errorCode;
    public GymException(String message) {
        super(message);       
        this.errorCode = 0;
    }
    public GymException(String message, int errorCode) {
        super(message);        
        this.errorCode = errorCode;
    }

    public int getErrorCode() {
        return errorCode;
    }
}
