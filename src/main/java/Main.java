import model.Order;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import service.OrderService;

public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        var service = context.getBean(OrderService.class);
        System.out.println(service.addOrder(new Order(1, "Chibuk")));
        System.out.println(service.addOrder(new Order(2, "Puchkov")));
        System.out.println(service.getOrderHistory());
    }
}
