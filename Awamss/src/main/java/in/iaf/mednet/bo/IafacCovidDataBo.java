package in.iaf.mednet.bo;

import java.io.Serializable;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class IafacCovidDataBo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Long id;

	private String beneficiaryType;

	private RelationId relationId;

	private ServiceNo serviceNo;

	private String fullName;

	private Cmd cmd;

	private Stn stn;
	
	private Unit unit;

	private BatchNo1Vacc batchNo1Vacc;

	private Date adminDate1Vacc;

	private Smc1 smc1;

	private String mobileNo ;

	private Integer age;

	private Long adharNo;

	private BatchNo2Vacc batchNo2Vacc;

	private Date adminDate2Vacc;

	private Smc2 smc2;

	private String dependentName;
	
	private String comorbidities;

	private String dataAsOn;
	
}
