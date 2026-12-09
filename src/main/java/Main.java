import model.Order;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import service.OrderService;

public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        var service = context.getBean(OrderService.class);

        service.addOrder(new Order(1, "Chibuk"));

        try {
            System.out.println(service.addOrder(new Order(-999999999, "Puchkov")));
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println(service.getOrderHistory());
    }
}
