package in.iaf.sharedAPI.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * @author Shubham Gupta
 *
 */

@Aspect
@Component
public class SharedAPILoggingAspect {

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Pointcut("execution(* in.iaf.sharedAPI.controller.*.*(..))")
	private void forControllerPackage() {}

	@Pointcut("execution(* in.iaf.sharedAPI.service.*.*(..))")
	private void forServicePackage() {}

	@Pointcut("execution(* in.iaf.sharedAPI.dao.*.*(..))")
	private void forDaoPackage() {}

	@Pointcut("forControllerPackage() || forServicePackage() || forDaoPackage()")
	private void forAppFlow() {}

	/*@Before("forAppFlow()")
	private void before(JoinPoint theJoinPoint) {

		String theMethod = theJoinPoint.getSignature().toShortString();
		logger.info("=====>> in @Before: calling method: "+theMethod);

		Object[] args = theJoinPoint.getArgs();
		for (Object tempArg : args) {
			logger.info("=====>> argument: "+tempArg);
		}
	}

	@AfterReturning(
			pointcut = "forAppFlow()",
			returning = "theResult"
			)
	public void afterReturning(JoinPoint theJoinPoint, Object theResult) {

		String theMethod = theJoinPoint.getSignature().toShortString();
		logger.info("=====>> in @AfterReturning: from method: "+theMethod);

		logger.info("=====>> result: "+theResult);
	}*/

	@Around("forServicePackage()")
	public Object profileStrategyMethods(ProceedingJoinPoint pjp) throws Throwable {

		long start = System.currentTimeMillis();
		Object output = null;
		logger.info("=====>> Class:"+pjp.getTarget().getClass()+" entry -> method ->"+pjp.getSignature().getName());
		try{
			output = pjp.proceed();
			long elapsedTime = System.currentTimeMillis() - start;
			logger.info("=====>> Method execution time: " + elapsedTime + " milliseconds.");
			logger.info("=====>> Class:"+pjp.getTarget().getClass()+" exit -> method ->"+pjp.getSignature().getName());
		} finally {
            //Do Something useful, If you have
        }

		return output;
	}

}
