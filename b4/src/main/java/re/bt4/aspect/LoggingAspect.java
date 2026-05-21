package re.bt4.aspect;



import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @AfterThrowing(
            pointcut = "execution(* re.bt4.service..*(..))",
            throwing = "ex"
    )
    public void logError(
            JoinPoint joinPoint,
            Exception ex
    ) {

        String methodName =
                joinPoint.getSignature().getName();

        System.out.println("========== ERROR LOG ==========");
        System.out.println("Method: " + methodName);
        System.out.println("Exception: " + ex.getMessage());
        System.out.println("================================");
    }
}