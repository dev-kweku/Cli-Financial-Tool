import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) throws IllegalAccessException {


       Scanner input=new Scanner(System.in);

        String accountId;
        String owner;
        BigDecimal openingBalance;

        System.out.println("Hello new Customer input your account Id : ");
        accountId=input.nextLine();
        System.out.println("User account is :" + accountId);

        System.out.println("Hello " + accountId + " please input your account name :");
        owner=input.nextLine();

        System.out.println("Hello " + owner + " your account is opened \nOne step left.  ");


        System.out.println("Deposit minimum amount of == GHS500 into your account ");
        openingBalance=input.nextBigDecimal();
//        if(openingBalance.compareTo(BigDecimal.TEN)<500){
//            throw new IllegalArgumentException("account opening amount is less the minimum ");
//        }
        System.out.println(accountId + " Your account opening balance is " + openingBalance);

        BankAccount account =new BankAccount(accountId,owner,openingBalance);
        System.out.println(account.getAccountOwner());



    }

    public static BigDecimal addBalance(BigDecimal a,BigDecimal b){
        return a.add(b).setScale(2, RoundingMode.HALF_EVEN);
    }
}