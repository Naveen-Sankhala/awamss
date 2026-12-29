package in.iaf.database.mednet.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

@ApiIgnore
@Entity
@Table(name="IAFAC_COVID_DATA")
@Setter @Getter
public class IafacCovidData {

	@Id
	@Column(name="Id")
	private Long id;


	@Column(name="BENEFICIARY_TYPE")
	private String beneficiaryType;


	@Column(name="REL_CODE")
	private String relCode;


	@Column(name="REL_NAME")
	private String relName;


	@Column(name="SERVICE_NO")
	private String serviceNo;


	@Column(name="RANK")
	private String rank;


	@Column(name="FULL_NAME")
	private String fullName;


	@Column(name="COMMAND_CODE")
	private String commandCode;


	@Column(name="COMMAND_NAME")
	private String commandName;


	@Column(name="STN_UNIT_CODE")
	private String stnUnitCode;


	@Column(name="STN_UNIT_NAME")
	private String stnUnitName;


	@Column(name="UNIT_UNIT_CODE")
	private String unitCode;


	@Column(name="UNIT_UNIT_NAME")
	private String unitName;


	@Column(name="VACC1_BATCHNO")
	private String vacc1BatchNo;


	@Column(name="VACC1_DOESTYPE")
	private Integer vacc1DoesType;


	@Column(name="VACC1_MANUFACTURER")
	private String vacc1Manufacturer;


	@Column(name="VACC1_ADMINDATE")
	private Date vacc1AdminDate;


	@Column(name="VACC1_SMCCODE")
	private String vacc1SmcCode;


	@Column(name="VACC1_SMCUNITNAME")
	private String vacc1SmcUnitName;


	@Column(name="MOBILE_NO")
	private String mobileNo ;


	@Column(name="AGE")
	private Integer age;


	@Column(name="ADHAR_NO")
	private Long adharNo;


	@Column(name="VACC2_BATCHNO")
	private String vacc2BatchNo;


	@Column(name="VACC2_DOESTYPE")
	private Integer vacc2DoesType;


	@Column(name="VACC2_MANUFACTURER")
	private String vacc2Manufacturer;


	@Column(name="VACC2_ADMINDATE")
	private Date vacc2AdminDate;


	@Column(name="VACC2_SMCCODE")
	private String vacc2SmcCode;


	@Column(name="VACC2_SMCUNITNAME")
	private String vacc2SmcUnitName ;


	@Column(name="DEPENDENT_NAME")
	private String dependentName;


	@Column(name="COMORBIDITIES")
	private String comorbidities;


	@Column(name="DATA_AS_ON")
	private String dataAsOn;


	@Column(name="VACC1_SMC_ID")
	private Integer VACC1_SMC_ID;


	@Column(name="VACC2_SMC_ID")
	private Integer VACC2_SMC_ID;


}
