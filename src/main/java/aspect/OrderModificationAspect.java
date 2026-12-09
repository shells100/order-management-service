package aspect;

import model.Order;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class OrderModificationAspect {
//    @Around("execution(* service.OrderService.addOrder(..))")
//    public String mod(ProceedingJoinPoint joinPoint) throws Throwable {
//        Order arg = (Order) joinPoint.getArgs()[0];
//        joinPoint.proceed(new Order[]
//                {new Order(arg.getId(), arg.getTitle().toUpperCase())});
//
//        return "ORDER_CREATED";
//    }
}
