import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionAnalytics {
    public static BigDecimal totalDebits(List<Transaction> txns){
        return  txns.stream()
                .filter(t->t.type()==TransactionType.CREDIT)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO,BigDecimal::add);
    }

    public static BigDecimal totalCredits(List<Transaction> txsn){
        return  txsn.stream()
                .filter(t->t.type()==TransactionType.CREDIT)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO,BigDecimal::add);
    }
    public static Map<TransactionType,Long> countByType(List<Transaction> txsn){
        return  txsn.stream()
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
    }

    public static List<Transaction> largeTransactions(List<Transaction> txsn,BigDecimal threshold){
        return txsn.stream().filter(t->t.amount()
                .compareTo(threshold) > 0)
                .sorted((a,b)->b.amount()
                        .compareTo(a.amount()))
                .collect(Collectors.toList());
    }
}
