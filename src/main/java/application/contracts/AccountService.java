package application.contracts;

import application.abstractions.RepositoryNullException;

import java.math.BigDecimal;
import java.util.List;

public interface AccountService {
    BigDecimal getBalance() throws RepositoryNullException, AccountNullException;
    void withdrawMoney(BigDecimal amount) throws InvalidOperationException;
    void depositMoney(BigDecimal amount) throws InvalidOperationException;
    void createNewAccount(String id, String pin) throws RepositoryNullException, InvalidOperationException;
    void logIntoAccount(String id, String pin) throws RepositoryNullException, AccountNullException;
    void logOutOfAccount();
    List<String> getHistory() throws RepositoryNullException, AccountNullException;
    void recordOperation(String operation) throws RepositoryNullException, AccountNullException;
}