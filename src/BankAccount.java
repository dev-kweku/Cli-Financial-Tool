import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankAccount {
    private final String accountId;
    private final String owner;
//    private final String type;
    private BigDecimal balance;
    private final List<Transaction> ledger=new ArrayList<>();


    public BankAccount(String accountId,String owner,BigDecimal openingBalance) throws IllegalAccessException {
        if(openingBalance.compareTo(BigDecimal.ZERO)<0)
            throw new IllegalAccessException("Opening Balance cannot be negative");

        this.accountId=accountId;
        this.owner=owner;
        this.balance=openingBalance.setScale(2, RoundingMode.HALF_EVEN);
    }
    public void deposit(BigDecimal amount,String description){
        if(amount.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance=balance.add(amount);
        ledger.add(new Transaction(TransactionType.CREDIT,amount,description, Instant.now()));
    }

    public void withdraw(BigDecimal amount,String description){
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Amount must be positive");
        }
        if(amount.compareTo(BigDecimal.ZERO)<0){
            throw new InsufficientFundsException(accountId,balance,amount);
        }

        balance=balance.subtract(amount);
        ledger.add(new Transaction(
                TransactionType.
                        DEBIT,
                amount,
                description,
                Instant.now()
        ));
    }

    public BigDecimal getBalance(){return balance;}
    public List<Transaction> getLedger(){
        return Collections.unmodifiableList(ledger);
    }

    public String getAccountOwner(){return owner;}



}

