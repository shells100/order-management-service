package repository;

import model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LocalOrderRepository implements OrderRepository {
    private final List<Order> vault = new ArrayList<>();

    @Override
    public String save(Order order) {
        vault.add(order);
        return "SUCCESS";
    }

    @Override
    public List<Order> getVault() {
        return List.copyOf(vault);
    }
}
