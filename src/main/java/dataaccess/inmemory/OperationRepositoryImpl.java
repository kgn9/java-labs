package dataaccess.inmemory;

import application.abstractions.OperationRepository;
import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
public class OperationRepositoryImpl implements OperationRepository {
    private Map<String, List<String>> accountOperations;

    @Override
    public List<String> getHistory(String id) {
        return accountOperations.get(id);
    }

    @Override
    public void record(String id, String operation) {
        accountOperations.get(id).add(operation);
    }

    @Override
    public void addAccount(String id) {
        accountOperations.put(id, new ArrayList<>());
    }
}
