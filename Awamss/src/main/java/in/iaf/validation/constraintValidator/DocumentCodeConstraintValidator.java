package in.iaf.validation.constraintValidator;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import in.iaf.validation.annotation.DocumentCode;

/**
 * @author Shubham Gupta
 *
 */

public class DocumentCodeConstraintValidator implements ConstraintValidator<DocumentCode, String>{
	
	private String CodePrefix;

	@Override
	public void initialize(DocumentCode AFMSF3BDocCode) {
		CodePrefix=AFMSF3BDocCode.value();
	}
	
	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		boolean result;
		if(value!=null) {
			result=value.startsWith(CodePrefix);
		}
		else {
			result=true;
		}
		return result;
	}

}
