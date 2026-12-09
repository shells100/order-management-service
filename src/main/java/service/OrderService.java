package service;

import annotation.Auditable;
import model.Order;
import org.springframework.stereotype.Service;
import repository.OrderRepository;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    @Auditable
    public String addOrder(Order order) {
        if (order.getId() <= 0) {
            throw new IllegalArgumentException();
        }

        return repository.save(order);
    }

    public List<Order> getOrderHistory() {
        return repository.getVault();
    }
}
