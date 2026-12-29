package in.iaf.jwt.resource;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;

/**
 * @author Shubham Gupta
 *
 */
@Getter
public class JwtTokenResponse implements Serializable{


	/**
	 * 
	 */
	private static final long serialVersionUID = -2215721945841313506L;
	
	private final String token;
	private final String refreshToken;
	private final String serviceNumber;
	private final String hospitalName;
	private final String userName;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy hh:mm:ss")
	private final LocalDateTime lastLoggedInTime;
	
	
	public JwtTokenResponse(String token, String refreshToken, String serviceNumber, String hospitalName, String userName, LocalDateTime lastLoggedInTime) {
		this.token = token;
		this.refreshToken = refreshToken;
		this.serviceNumber = serviceNumber;
		this.hospitalName = hospitalName;
		this.userName = userName;
		this.lastLoggedInTime = lastLoggedInTime;
	}



}