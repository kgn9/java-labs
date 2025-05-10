package application.abstractions;

import java.util.List;

public interface OperationRepository {
    List<String> getHistory(String id);
    void record(String id, String operation);
    void addAccount(String id);
}
