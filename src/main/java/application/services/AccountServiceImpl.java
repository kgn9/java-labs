package application.services;

import application.abstractions.RepositoryNullException;
import application.abstractions.OperationRepository;
import application.contracts.AccountNullException;
import application.contracts.AccountService;
import application.abstractions.AccountRepository;
import application.contracts.InvalidOperationException;
import application.models.CurrentAccount;

import java.math.BigDecimal;
import java.util.List;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final CurrentAccount currentAccount;
    private final AccountRepository accountRepository;
    private final OperationRepository operationRepository;

    @Override
    public BigDecimal getBalance() throws RepositoryNullException, AccountNullException {
        if (accountRepository == null) {
            throw new RepositoryNullException("Account repository is null in getBalance");
        }
        if (currentAccount.getAccount() == null) {
            throw new AccountNullException("Account is null in getBalance");
        }

        return accountRepository.getBalance(currentAccount.getAccount().id());
    }

    @Override
    public void withdrawMoney(BigDecimal amount) throws InvalidOperationException {
        BigDecimal balance;
        try {
            balance = getBalance();
        }
        catch (RepositoryNullException | AccountNullException e) {
            throw new InvalidOperationException("balance exception: " + e.getMessage());
        }

        if (balance.subtract(amount).compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidOperationException("Negative balance expected after operation");
        }

        accountRepository.updateBalance(currentAccount.getAccount().id(), balance.subtract(amount));

        try {
            recordOperation("withdraw money");
        }
        catch (RepositoryNullException | AccountNullException e) {
            throw new InvalidOperationException("record exception: " + e.getMessage());
        }
    }

    @Override
    public void depositMoney(BigDecimal amount) throws InvalidOperationException {
        BigDecimal balance;
        try {
            balance = getBalance();
        }
        catch (RepositoryNullException | AccountNullException e) {
            throw new InvalidOperationException("balance exception: " + e.getMessage());
        }

        if (balance.add(amount).compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidOperationException("Negative balance expected after operation");
        }

        accountRepository.updateBalance(currentAccount.getAccount().id(), balance.add(amount));

        try {
            recordOperation("deposit money");
        }
        catch (RepositoryNullException | AccountNullException e) {
            throw new InvalidOperationException("record exception: " + e.getMessage());
        }
    }

    @Override
    public void createNewAccount(String id, String pin) throws RepositoryNullException, InvalidOperationException {
        if (accountRepository == null) {
            throw new RepositoryNullException("Account repository is null in createNewAccount");
        }
        if (accountRepository.getAccount(id, pin) != null) {
            throw new InvalidOperationException("Account already exists");
        }

        accountRepository.addAccount(id, pin);
        operationRepository.addAccount(id);
    }

    @Override
    public void logIntoAccount(String id, String pin) throws RepositoryNullException, AccountNullException {
        if (accountRepository == null) {
            throw new RepositoryNullException("Account repository is null in logIntoAccount");
        }
        if (accountRepository.getAccount(id, pin) == null) {
            throw new AccountNullException("Account does not exists");
        }

        currentAccount.setAccount(accountRepository.getAccount(id, pin));
    }

    @Override
    public void logOutOfAccount() {
        currentAccount.setAccount(null);
    }

    @Override
    public List<String> getHistory() throws RepositoryNullException, AccountNullException {
        if (operationRepository == null) {
            throw new RepositoryNullException("Operation repository is null in getHistory");
        }
        if (currentAccount.getAccount() == null) {
            throw new AccountNullException("Account is null in getHistory");
        }

        return operationRepository.getHistory(currentAccount.getAccount().id());
    }

    @Override
    public void recordOperation(String operation) throws RepositoryNullException, AccountNullException {
        if (operationRepository == null) {
            throw new RepositoryNullException("Operation repository is null in recordOperation");
        }
        if (currentAccount.getAccount() == null) {
            throw new AccountNullException("Account is null in recordOperation");
        }

        operationRepository.record(currentAccount.getAccount().id(), operation);
    }
}
