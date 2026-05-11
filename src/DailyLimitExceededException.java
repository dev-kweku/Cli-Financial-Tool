import java.math.BigDecimal;

public class DailyLimitExceededException extends FinancialException {
    public DailyLimitExceededException(BigDecimal limit,BigDecimal attempted)
    {
        super("DAILY_LIMIT_EXCEEDED",
                String.format(
                        "Daily limit %.2f exceeded (attempted: %.2f)",
                        limit,
                        attempted
                ));
    }
}
