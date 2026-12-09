package aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;

import java.util.logging.Logger;

@Aspect
@Order(1)
public class LoggingAspect {
    private final Logger logger = Logger.getLogger("Logger");

    @Around("execution(* service.OrderService.*(..))")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
        logger.info(joinPoint.getSignature().getName() + " " + joinPoint.getArgs());
        logger.info("До выполнения");
        Object result = joinPoint.proceed();
        logger.info("После выполнения");

        return result;
    }
}
