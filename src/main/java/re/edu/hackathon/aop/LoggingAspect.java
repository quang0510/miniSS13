package re.edu.hackathon.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* re.edu.hackathon.service..*(..))")
    public void handleLogMethodInService(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("Method called: {} at {}", methodName, LocalDateTime.now());
    }
}