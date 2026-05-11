import java.math.BigDecimal;
import java.time.Instant;

public record Transaction(
        TransactionType type,
        BigDecimal amount,
        String description,
        Instant timestamp
){}

