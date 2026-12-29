package in.iaf.database.awamss.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

@ApiIgnore
@Entity
@Table(name="IAFAC_PERS")
@Setter @Getter
public class IafacPers {
	
	@Id
	@Column(name="id")
	private Long id;
	
	@Column(name="SERVICENUMBER")
	private Long servicenumber;
	
	@Column(name="CHKSUFFIX")
	private String  CHKSUFFIX;
	
	@Column(name="FIRSTNAME")
	private String  FIRSTNAME;
	@Column(name="LASTNAME")
	private String  LASTNAME;
	@Column(name="RANKID")
	private Long RANKID;
	@Column(name="RANKNAMEFULL")
	private String  RANKNAMEFULL;
	@Column(name="RANKNAMESHORT")
	private String  RANKNAMESHORT;
	@Column(name="BRANCHTRADEID")
	private String  BRANCHTRADEID;
	@Column(name="TRADEFULLNAME")
	private String  TRADEFULLNAME;
	@Column(name="TRADENAME")
	private String  TRADENAME;
	@Column(name="AIRWARRIORCATEGORYFLAG")
	private String  AIRWARRIORCATEGORYFLAG;
	@Column(name="UNITSHORTNAME")
	private String  UNITSHORTNAME;
	@Column(name="AFROUNITID")
	private String  AFROUNITID;
	@Column(name="DOB")
	private String  DOB;
	@Column(name="DOC")
	private String  DOC;
	@Column(name="GENDER")
	private String  GENDER;
	@Column(name="AADHAAR")
	private String  AADHAAR	;
	@Column(name="IS_ACTIVE")
	private Long IS_ACTIVE;
	@Column(name="UNITID")
	private String  UNITID;
	
}
