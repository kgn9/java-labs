package presentation.console;

import application.abstractions.RepositoryNullException;
import application.contracts.AccountNullException;
import application.contracts.AccountService;
import application.contracts.InvalidOperationException;
import lombok.AllArgsConstructor;

import java.util.Scanner;

@AllArgsConstructor
public class ConsoleInput {
    private final AccountService accountService;

    public void logIn() {
        Scanner in = new Scanner(System.in);

        System.out.print(
                """
                1. Log in to account
                2. Create account
                """);
        switch (in.nextInt()) {
            case 1: {
                in.nextLine();
                System.out.print("Enter account id: ");
                String id = in.nextLine();

                System.out.print("Enter pin: ");
                String pin = in.nextLine();

                try {
                    accountService.logIntoAccount(id, pin);
                }
                catch (RepositoryNullException | AccountNullException e) {
                    System.out.println(e.getMessage());
                }

                break;
            }
            case 2: {
                in.nextLine();
                System.out.print("Enter account id: ");
                String id = in.nextLine();

                System.out.print("Enter pin: ");
                String pin = in.nextLine();

                try {
                    accountService.createNewAccount(id, pin);
                    accountService.logIntoAccount(id, pin);
                }
                catch (RepositoryNullException | AccountNullException | InvalidOperationException e) {
                    System.out.println(e.getMessage());
                }

                break;
            }
            default: {
                System.out.println("Incorrect input");

                break;
            }
        }
    }

    public void run() {
        Scanner in = new Scanner(System.in);

        System.out.print(
                """
                1. Show balance
                2. Deposit money
                3. Withdraw money
                4. Get operations history
                5. Log out
                Choose operation:
                """);
        switch (in.nextInt()) {
            case 1:
                try {
                    System.out.println(accountService.getBalance());
                }
                catch (RepositoryNullException | AccountNullException e) {
                    System.out.println(e.getMessage());
                }

                break;
            case 2:
                System.out.print("Amount: ");

                try {
                    accountService.depositMoney(in.nextBigDecimal());
                }
                catch (InvalidOperationException e) {
                    System.out.println(e.getMessage());
                }

                break;
            case 3:
                System.out.print("Amount: ");

                try {
                    accountService.withdrawMoney(in.nextBigDecimal());
                }
                catch (InvalidOperationException e) {
                    System.out.println(e.getMessage());
                }

                break;
            case 4:
                try {
                    System.out.println(accountService.getHistory());
                }
                catch (RepositoryNullException | AccountNullException e) {
                    System.out.println(e.getMessage());
                }

                break;
            case 5:
                accountService.logOutOfAccount();
                logIn();

                break;
            default:
                System.out.println("Incorrect input");

                break;
        }
    }
}
