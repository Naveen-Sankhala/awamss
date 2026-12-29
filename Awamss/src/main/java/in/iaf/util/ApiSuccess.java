package in.iaf.util;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Shubham Gupta
 *
 */

@Setter @Getter
public class ApiSuccess {
	private Boolean success;
    private String message;

    public ApiSuccess(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}
