import aspect.AuditAspect;
import aspect.LoggingAspect;
import aspect.OrderModificationAspect;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan({"aspect, repository, service"})
@EnableAspectJAutoProxy
public class ApplicationConfig {
    @Bean
    public LoggingAspect loggingAspect() {
        return new LoggingAspect();
    }

    @Bean
    public OrderModificationAspect modificationAspect() {
        return new OrderModificationAspect();
    }

    @Bean
    public AuditAspect auditAspect() {
        return new AuditAspect();
    }
}
