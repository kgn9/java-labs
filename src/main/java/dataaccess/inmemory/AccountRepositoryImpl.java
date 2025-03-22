package dataaccess.inmemory;

import application.abstractions.AccountRepository;
import application.models.Account;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;

@AllArgsConstructor
public class AccountRepositoryImpl implements AccountRepository {
    private Map<String, BigDecimal> accountBalance;
    private Map<String, String> accountPin;

    @Override
    public BigDecimal getBalance(String id) {
        return accountBalance.get(id);
    }

    @Override
    public Account getAccount(String id, String pin) {
        if (accountPin.get(id) != null && accountPin.get(id).equals(pin)) {
            return new Account(id);
        }

        return null;
    }

    @Override
    public void updateBalance(String id, BigDecimal balance) {
        if (accountBalance.get(id) == null) {
            return;
        }

        accountBalance.put(id, balance);
    }

    @Override
    public void addAccount(String id, String pin) {
        accountPin.put(id, pin);
        accountBalance.put(id, BigDecimal.ZERO);
    }
}
