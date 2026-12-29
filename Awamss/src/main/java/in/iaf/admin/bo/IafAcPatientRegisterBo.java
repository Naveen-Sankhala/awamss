package in.iaf.admin.bo;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class IafAcPatientRegisterBo {
	
	private String servicenumber;
	private String firstname;
	private String rankid;
	private String branchtradeid;
	private String aviationstatus;
	private String afrounitid;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private Date dob;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private Date doc;
	private String gender;
	private String pan;
	private Long aadhaar;
	private String residenceaddress;
	private String permanentaddress;
	private String phone_no;
	private String chksuffix;
	
}
