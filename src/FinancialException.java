public class FinancialException extends RuntimeException {
    private final String errorCode;

    public FinancialException(String errorCode,String message) {
        super(message);
        this.errorCode=errorCode;
    }
    public String getErrorCode(){return errorCode;}
}
