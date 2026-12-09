package aspect;

import model.Order;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import java.util.logging.Logger;

@Aspect
@org.springframework.core.annotation.Order(2)
public class OrderModificationAspect {
    private final Logger logger = Logger.getLogger("Logger");
    @Around("execution(* service.OrderService.addOrder(..))")
    public String mod(ProceedingJoinPoint joinPoint) throws Throwable {
        Order arg = (Order) joinPoint.getArgs()[0];
        logger.info("До выполнения");
        joinPoint.proceed(new Order[]
                {new Order(arg.getId(), arg.getTitle().toUpperCase())});
        logger.info("После выполнения");

        return "ORDER_CREATED";
    }
}
