public class AccountFrozenException extends FinancialException{

    public AccountFrozenException(String accountId) {

        super("ACCOUNT_FROZEN","Account " +
                accountId +
                " is Frozen and cannot process transactions");
    }
}
