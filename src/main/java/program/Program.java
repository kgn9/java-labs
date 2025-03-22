package program;

import application.models.CurrentAccount;
import application.services.AccountServiceImpl;
import dataaccess.inmemory.AccountRepositoryImpl;
import dataaccess.inmemory.OperationRepositoryImpl;
import presentation.console.ConsoleInput;

import java.util.HashMap;

public class Program {
    public static void main() {
        ConsoleInput consoleInput = new ConsoleInput(
                new AccountServiceImpl(
                        new CurrentAccount(null),
                        new AccountRepositoryImpl(new HashMap<>(), new HashMap<>()),
                        new OperationRepositoryImpl(new HashMap<>())));

        consoleInput.logIn();

        while (true) {
            consoleInput.run();
        }
    }
}
