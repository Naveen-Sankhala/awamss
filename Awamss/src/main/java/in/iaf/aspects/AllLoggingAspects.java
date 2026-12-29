package in.iaf.aspects;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Aspect
@Component
@Slf4j
public class AllLoggingAspects {

	@Pointcut("execution(* in.iaf.*.controller.*.*(..))")
	private void forControllerPackage() {}

	@Pointcut("execution(* in.iaf.*.service.*.*(..))")
	private void forServicePackage() {}

	@Pointcut("execution(* in.iaf.*.dao.*.*(..))")
	private void forDaoPackage() {}

	@Pointcut(" forServicePackage() || forDaoPackage()")
	private void forAppFlow() {}
	
	@AfterThrowing(pointcut="forAppFlow()",throwing = "ex")
	public void doRecoveryActions(JoinPoint joinPoint, Throwable ex) {

		Signature signature = joinPoint.getSignature();
		String methodName = signature.getName();
		String stuff = signature.toString();
		String arguments = Arrays.toString(joinPoint.getArgs());

		if(ex.getMessage().equalsIgnoreCase("Invalid Token...!!!") || ex.getMessage().equalsIgnoreCase("No Record Found...!!!")) {
			log.warn(ex.getMessage());
		}
		else {
			
			log.error("We have caught exception in method: " + methodName + " with arguments " + arguments + 
					"\n                         and the full toString: " + stuff +
					"\n                         the exception is: " + ex.getMessage());
					//"\n                         Error Class is :: "+ ex.getStackTrace()[0].getClassName()+" Method :: "+ex.getStackTrace()[0].getMethodName()+" Line No. :: "+ex.getStackTrace()[0].getLineNumber());
			log.error("error trace is",ex);
		}
	}
}
