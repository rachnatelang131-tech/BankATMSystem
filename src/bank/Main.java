package bank;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account = null;

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       WELCOME TO ATM");
            System.out.println("================================");

            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("\nEnter Your Choice: ");

            try {

                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        if (account != null) {

                            System.out.println("Account Already Exists!");

                        } else {

                            sc.nextLine();

                            System.out.print("Enter Account Holder Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Account Number: ");
                            String number = sc.nextLine();

                            System.out.print("Enter Initial Balance: ");
                            double balance = sc.nextDouble();

                            if (balance < 0) {
                                System.out.println("Initial Balance Cannot Be Negative!");
                            } else {
                                account = new BankAccount(name, number, balance);

                                System.out.println("Account Created Successfully!");
                            }
                        }

                        break;

                    case 2:

                        if (account == null) {

                            System.out.println("Please Create an Account First!");

                        } else {

                            System.out.print("Enter Deposit Amount: ");
                            double deposit = sc.nextDouble();

                            account.deposit(deposit);

                        }

                        break;

                    case 3:

                        if (account == null) {

                            System.out.println("Please Create an Account First!");

                        } else {

                            System.out.print("Enter Withdrawal Amount: ");
                            double withdraw = sc.nextDouble();

                            account.withdraw(withdraw);

                        }

                        break;

                    case 4:

                        if (account == null) {

                            System.out.println("Please Create an Account First!");

                        } else {

                            account.checkBalance();

                        }

                        break;

                    case 5:

                        if (account == null) {

                            System.out.println("Please Create an Account First!");

                        } else {

                            account.showTransactions();

                        }

                        break;

                    case 6:

                        System.out.println("Thank You For Using Our ATM!");
                        break;

                    default:

                        System.out.println("Invalid Choice! Try Again.");

                }

            } catch (java.util.InputMismatchException e) {

                System.out.println("Invalid Input! Please Enter Correct Values.");

                sc.nextLine();

                choice = 0;

            }

        } while (choice != 6);

        sc.close();
    }
}
