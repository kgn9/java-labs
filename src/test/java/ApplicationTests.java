import application.abstractions.AccountRepository;
import application.abstractions.OperationRepository;
import application.abstractions.RepositoryNullException;
import application.contracts.AccountNullException;
import application.contracts.AccountService;
import application.contracts.InvalidOperationException;
import application.models.Account;
import application.models.CurrentAccount;
import application.services.AccountServiceImpl;
import dataaccess.inmemory.AccountRepositoryImpl;
import dataaccess.inmemory.OperationRepositoryImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ApplicationTests {
    @Tag("Application")
    @Test
    public void logIntoAccountTest() {
        HashMap<String, String> accountPin = new HashMap<>();
        accountPin.put("1234", "1234");

        CurrentAccount ca = new CurrentAccount(new Account("0000"));
        AccountRepository ar = new AccountRepositoryImpl(new HashMap<>(), accountPin);
        OperationRepository or = new OperationRepositoryImpl(new HashMap<>());

        AccountService as = new AccountServiceImpl(ca, ar, or);

        Assertions.assertDoesNotThrow(() -> as.logIntoAccount("1234", "1234"));
        Assertions.assertEquals("1234", ca.getAccount().id());
    }

    @Tag("Application")
    @Test
    public void createNewAccountTest() {
        HashMap<String, String> accountPin = new HashMap<>();

        CurrentAccount ca = new CurrentAccount(new Account("0000"));
        AccountRepository ar = new AccountRepositoryImpl(new HashMap<>(), accountPin);
        OperationRepository or = new OperationRepositoryImpl(new HashMap<>());

        AccountService as = new AccountServiceImpl(ca, ar, or);

        Assertions.assertDoesNotThrow(() -> as.createNewAccount("1234", "1234"));
        Assertions.assertEquals("1234", accountPin.get("1234"));
    }

    @Tag("Application")
    @Test
    public void getBalanceTest() {
        HashMap<String, BigDecimal> accountBalance = new HashMap<>();

        CurrentAccount ca = new CurrentAccount(new Account("0000"));
        AccountRepository ar = new AccountRepositoryImpl(accountBalance, new HashMap<>());
        OperationRepository or = new OperationRepositoryImpl(new HashMap<>());

        AccountService as = new AccountServiceImpl(ca, ar, or);

        Assertions.assertDoesNotThrow(() -> as.createNewAccount("1234", "1234"));
        Assertions.assertDoesNotThrow(() -> as.logIntoAccount("1234", "1234"));

        accountBalance.put("1234", BigDecimal.valueOf(150));

        try {
            Assertions.assertEquals(BigDecimal.valueOf(150), as.getBalance());
        }
        catch (Exception e) {
            Assertions.assertDoesNotThrow(as::getBalance);
        }
    }

    @Tag("Application")
    @Test
    public void depositMoneyTest() {
        HashMap<String, BigDecimal> accountBalance = new HashMap<>();

        CurrentAccount ca = new CurrentAccount(new Account("0000"));
        AccountRepository ar = new AccountRepositoryImpl(accountBalance, new HashMap<>());
        OperationRepository or = new OperationRepositoryImpl(new HashMap<>());

        AccountService as = new AccountServiceImpl(ca, ar, or);

        Assertions.assertDoesNotThrow(() -> as.createNewAccount("1234", "1234"));
        Assertions.assertDoesNotThrow(() -> as.logIntoAccount("1234", "1234"));

        accountBalance.put("1234", BigDecimal.valueOf(150));

        Assertions.assertDoesNotThrow(() -> as.depositMoney(BigDecimal.valueOf(50)));

        try {
            Assertions.assertEquals(BigDecimal.valueOf(200), as.getBalance());
        }
        catch (Exception e) {
            Assertions.assertDoesNotThrow(as::getBalance);
        }
    }

    @Tag("Application")
    @Test
    public void withdrawMoneyTest() {
        CurrentAccount ca = new CurrentAccount(new Account("0000"));
        AccountRepository ar = new AccountRepositoryImpl(new HashMap<>(), new HashMap<>());
        OperationRepository or = new OperationRepositoryImpl(new HashMap<>());

        AccountService as = new AccountServiceImpl(ca, ar, or);

        Assertions.assertDoesNotThrow(() -> as.createNewAccount("1234", "1234"));
        Assertions.assertDoesNotThrow(() -> as.logIntoAccount("1234", "1234"));
        Assertions.assertDoesNotThrow(() -> as.depositMoney(BigDecimal.valueOf(150)));
        Assertions.assertDoesNotThrow(() -> as.withdrawMoney(BigDecimal.valueOf(50)));

        try {
            Assertions.assertEquals(BigDecimal.valueOf(100), as.getBalance());
        }
        catch (Exception e) {
            Assertions.assertDoesNotThrow(as::getBalance);
        }
    }

    @Tag("Application")
    @Test
    public void operationHistoryTest() {
        CurrentAccount ca = new CurrentAccount(new Account("0000"));
        AccountRepository ar = new AccountRepositoryImpl(new HashMap<>(), new HashMap<>());
        OperationRepository or = new OperationRepositoryImpl(new HashMap<>());

        AccountService as = new AccountServiceImpl(ca, ar, or);

        Assertions.assertDoesNotThrow(() -> as.createNewAccount("1234", "1234"));
        Assertions.assertDoesNotThrow(() -> as.logIntoAccount("1234", "1234"));
        Assertions.assertDoesNotThrow(() -> as.depositMoney(BigDecimal.valueOf(150)));
        Assertions.assertDoesNotThrow(() -> as.withdrawMoney(BigDecimal.valueOf(50)));

        List<String> h = new ArrayList<>();
        h.add("deposit money");
        h.add("withdraw money");

        try {
            Assertions.assertArrayEquals(h.toArray(), as.getHistory().toArray());
        }
        catch (Exception e) {
            Assertions.assertDoesNotThrow(as::getBalance);
        }
    }

    @Tag("ApplicationNegative")
    @Test
    public void logIntoAccountTestNoAccount() {
        HashMap<String, String> accountPin = new HashMap<>();

        CurrentAccount ca = new CurrentAccount(new Account("0000"));
        AccountRepository ar = new AccountRepositoryImpl(new HashMap<>(), accountPin);
        OperationRepository or = new OperationRepositoryImpl(new HashMap<>());

        AccountService as = new AccountServiceImpl(ca, ar, or);

        Assertions.assertThrows(AccountNullException.class, () -> as.logIntoAccount("1234", "1234"));
    }

    @Tag("ApplicationNegative")
    @Test
    public void getBalanceTestNullRepository() {
        CurrentAccount ca = new CurrentAccount(new Account("0000"));
        OperationRepository or = new OperationRepositoryImpl(new HashMap<>());

        AccountService as = new AccountServiceImpl(ca, null, or);

        Assertions.assertThrows(RepositoryNullException.class, as::getBalance);
    }

    @Tag("ApplicationNegative")
    @Test
    public void withdrawMoneyTestNegativeBalance() {
        CurrentAccount ca = new CurrentAccount(new Account("0000"));
        AccountRepository ar = new AccountRepositoryImpl(new HashMap<>(), new HashMap<>());
        OperationRepository or = new OperationRepositoryImpl(new HashMap<>());

        AccountService as = new AccountServiceImpl(ca, ar, or);

        Assertions.assertDoesNotThrow(() -> as.createNewAccount("1234", "1234"));
        Assertions.assertDoesNotThrow(() -> as.logIntoAccount("1234", "1234"));
        Assertions.assertDoesNotThrow(() -> as.depositMoney(BigDecimal.valueOf(0)));

        Assertions.assertThrows(InvalidOperationException.class, () -> as.withdrawMoney(BigDecimal.valueOf(50)));
    }
}
