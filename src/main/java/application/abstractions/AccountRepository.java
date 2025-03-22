package application.abstractions;

import application.models.Account;

import java.math.BigDecimal;

public interface AccountRepository {
    BigDecimal getBalance(String id);
    Account getAccount(String id, String pin);
    void updateBalance(String id, BigDecimal balance);
    void addAccount(String id, String pin);
}
