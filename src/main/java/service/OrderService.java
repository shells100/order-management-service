package service;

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

    public String addOrder(Order order) {
        return repository.save(order);
    }

    public List<Order> getOrderHistory() {
        return repository.getVault();
    }
}
