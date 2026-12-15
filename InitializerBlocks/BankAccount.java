package InitializerBlocks;

public class BankAccount {
    private String accountNo ;
    private String status;
    double balance;
    static int i;
    {
        status = "Active";
        balance = 0.0;
        System.out.println("New Account is created :) " + (i++));
    }

    static{
        i = 1;
    }

    BankAccount(String accountNo){
        this.accountNo = accountNo;
    }
    BankAccount(String accountNo , double initialDeposit){
        balance = initialDeposit;
        this.accountNo = accountNo;
    }

    public static void main(String args[]){
        System.out.println("In side the main");
        BankAccount a1 = new BankAccount("acc:01");
        // System.out.println(a1.checking);
        BankAccount a2 = new BankAccount("acc:01" , 100);
    }
}

