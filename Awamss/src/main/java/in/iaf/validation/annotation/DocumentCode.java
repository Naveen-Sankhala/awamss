package in.iaf.validation.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

import in.iaf.validation.constraintValidator.DocumentCodeConstraintValidator;

/**
 * @author Shubham Gupta
 *
 */

@Constraint(validatedBy = DocumentCodeConstraintValidator.class)
@Target({ElementType.METHOD,ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface DocumentCode {
	
	//define default Doc Code
	public String value() default "ME";
	
	//define default error message
	public String message() default "Must Start with ME";
	
	//define default groups
	public Class<?>[] groups() default {};
	
	//define default payloads
	public Class<? extends Payload>[] payload() default {};

}
