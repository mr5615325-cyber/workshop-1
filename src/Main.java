import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int pass = 1234;
        double balance = 2500.75;
        int tryNumber = 3;

        while (tryNumber > 0){
            System.out.println("PIN : ");
            int pin = sc.nextInt();
            if(pin == pass){
                System.out.println("Login Successful");
                break;
            }
            else{
                System.out.println("Wrong PIN");
                tryNumber--;
            }
        }
        if(tryNumber==0){
            return;
        }

        int choice;
        double amount;
        do{
            System.out.println("1.Check Balance");
            System.out.println("2.Deposit");
            System.out.println("3.Whithdraw");
            System.out.println("4.Show Account Status");
            System.out.println("5.Exit");
            choice = sc.nextInt();

            switch (choice){

                case 1:
                    System.out.println(balance);

                    break;
                case 2:
                    System.out.println("Amount : ");
                    amount = sc.nextDouble();
                    if(amount>0) {
                        balance += amount;
                        System.out.println("Balance : " + balance);
                    }
                    else{
                        System.out.println("Invalid Amount");
                    }
                    break;
                case 3:
                    System.out.println("Amount : ");
                    amount = sc.nextDouble();
                    if(amount>0 && amount<balance) {
                        balance -= amount;
                        System.out.println("Balance : " + balance);
                    }
                    else{
                        System.out.println("Insuffcient Balance");
                    }
                    break;
                case 4:
                    if(balance>=5000){
                        System.out.println("VIP customer");
                    }
                    else if (balance>=1000&& balance<5000) {
                        System.out.println("Regular Customer");
                    }
                    else{
                        System.out.println("Low Balance");
                    }
                    break;
                case 5:
                    System.out.println("Thank You For Using Our ATM");

                    break;

                default:
                    System.out.println("Invalid Option");

            }

        }
        while (choice!=5);

    }
}