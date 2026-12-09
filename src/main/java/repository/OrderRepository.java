package repository;

import model.Order;

import java.util.List;

public interface OrderRepository {
    String save(Order order);
    List<Order> getVault();
}
