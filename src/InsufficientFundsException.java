import java.math.BigDecimal;

public class InsufficientFundsException extends FinancialException {
  private final BigDecimal available;
  private final BigDecimal requested;

  public InsufficientFundsException(String accountId, BigDecimal available,BigDecimal requested){
    super("INSUFFICIENT_FUNDS",String.format("Account %s has %.2f but %.2f was requested",
            accountId,available,requested));
    this.available=available;
    this.requested=requested;
  }
  }

