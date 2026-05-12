import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class Main{
    public static  void main(String[] args){
        try{
            BankAccount account=new BankAccount(
                    "ACC-FRIM-001","FRIMPSOFT ADMIN",
                    new BigDecimal("2000.00"));


            account.deposit(new BigDecimal("1500.00"),"Project Milestone: Payment Gateway API");
            account.deposit(new BigDecimal("350.75"),"Stock Dividend: GSE Data Sync");


            account.withdraw(new BigDecimal("120.00"),"Server Hosting - PostgreSQL/Redis");
            account.withdraw(new BigDecimal("45.50"),"Domain Renewal");

            List<Transaction> history=account.getLedger();

            System.out.println("FINANCIAL DASHBOARD");
            System.out.printf("Owner :%s | Account: %s%n",account.getAccountOwner(),"ACC-FRIM-001" );
            System.out.println("-----------------------------");

            BigDecimal totalIn=TransactionAnalytics.totalCredits(history);
            BigDecimal totalOut=TransactionAnalytics.totalDebits(history);

            System.out.printf("Total Deposits: GHS %10.2f%n",totalIn);
            System.out.printf("Total Expenses: GHS %10.2f%n",totalOut);
            System.out.printf("Final Balance: GHS %10.2f%n",account.getBalance());


            Map<TransactionType,Long> count=TransactionAnalytics.countByType(history);
            System.out.println("\nTransaction Activity:");
            count.forEach((type,counts)-> System.out.println(type + ": " + counts +" occurrences"));

            BigDecimal alertThreshold=new BigDecimal("500.00");
            List<Transaction> alerts=TransactionAnalytics.largeTransactions(history,alertThreshold);

            System.out.println("\n---HIGH VALUE ALERTS (Sorted High to Low) ---");
            alerts.forEach(t-> System.out.printf("ALERT: GHS %.2f - %s%n",t.amount(),t.description()));

        }catch(IllegalAccessException e){
            System.out.println("Error creating account :" + e.getMessage());
        }catch(Exception e){
            System.out.println("Transaction Error :" + e.getMessage());
        }
    }
}