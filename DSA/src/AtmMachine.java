import java.util.Scanner;

 class BankDisplay{
    public static void display(){
        System.out.println();
        System.out.println("1) Check Balance");
        System.out.println("2) Withdraw");
        System.out.println("3) Deposit");
        System.out.println("Enter a choice");
    }

    public void checkBal() {
        System.out.println("Current Balance: "+1000);
    }


}


class Bank extends BankDisplay{
    String name;
    int balance;
    int pass;

    public Bank(String name, int balance, int pass) {
        this.name = name;
        this.balance = balance;
        this.pass = pass;
    }

    public Boolean checkValidity(){
        System.out.print("Enter password: ");
        int acceptPass=new Scanner(System.in).nextInt();
        return acceptPass==pass;
    }

    public Boolean checkValidity(int acceptPass){
        return acceptPass==pass;
    }


    public void checkBal() {
        System.out.println("Current Balance: "+balance);
    }

    public void withdraw() {

        System.out.println("Enter amount to withdraw");
        int amount=new Scanner(System.in).nextInt();
        if (amount<balance){
            balance-=amount;
            System.out.println("Updated balance");
            System.out.println("Current balance is: "+ balance);

        }
        else{
            System.out.println("Not sufficient");
        }

    }

    public void deposit() {
        System.out.println("Enter amount to deposit");
        int amount=new Scanner(System.in).nextInt();
        balance+=amount;
    }
}

public class AtmMachine {
    public static void main(String[] args){
        Bank bank = new Bank("satyam",91500,171722);

        while (true){
            Bank.display();
            int c = new Scanner(System.in).nextInt();
            if(!bank.checkValidity()){
                System.out.println("Invalid Password");
                continue;
            }
            switch (c){
                case 1:
                    bank.checkBal();
                    break;
                case 2:
                    bank.withdraw();
                    break;
                case 3:
                    bank.deposit();
                    break;
            }
        }
    }
}
