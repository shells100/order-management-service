package aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;

@Aspect
@Order(3)
public class AuditAspect {
    @Before("@annotation(annotation.Auditable)")
    public void beforeAudit() {
        System.out.println("Начало");
    }

    @AfterReturning(value = "@annotation(annotation.Auditable)", returning = "result")
    public void afterReturnAudit(Object result) {
        System.out.println("Возвращено: " + result);
    }

    @AfterThrowing(value = "@annotation(annotation.Auditable)", throwing = "error")
    public void afterThrowingAudit(Throwable error) {
        System.out.println("Исключение " + error.getStackTrace());
    }

    @After("@annotation(annotation.Auditable)")
    public void afterAudit() {
        System.out.println("Закончилось все");
    }
}
