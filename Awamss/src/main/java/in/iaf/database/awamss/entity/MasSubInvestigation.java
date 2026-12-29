package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="MAS_SUB_INVESTIGATION")
@Setter @Getter
public class MasSubInvestigation {

	@Id
	@Column(name="SUB_INVESTIGATION_ID",length = 10)
	private Long subInvestigationId;
	
	@Column(name="SUB_INVESTIGATION_CODE",length =8)
	private String subInvestigationCode;
	
	@Column(name="SUB_INVESTIGATION_NAME",length =30)
	private String subInvestigationName;
	
	@Column(name="STATUS",length =1)
	private String status;
	
	@Column(name="UOM_ID",length = 10)
	private Long uomId;
	
	@Column(name="ORDER_NO",length = 10)
	private Integer orderNo;
	
	@Column(name="LAST_CHG_BY",length = 10)
	private Long lastChgBy;
	
	@Column(name="LAST_CHG_DATE")
	private LocalDateTime lastChgDate;
	
	@Column(name="RESULT_TYPE",length =1)
	private String resultType;
	
	@Column(name="COMPARISON_TYPE",length =1)
	private String comparisonType;
	
	@Column(name="CHARGE_CODE_ID",length = 10)
	private Long chargeCodeId;
	
	@Column(name="INVESTIGATION_ID",length = 10)
	private Long investigationId;
	
	@Column(name="MAIN_CHARGECODE_ID",length = 10)
	private Long mainChargeCodeId;
	
	@Column(name="SUB_CHARGECODE_ID",length = 10)
	private Long subChargeCodeId;
	
	@Column(name="SAMPLE_ID",length = 10)
	private Long sampleId;
	
	@Column(name="SHORT_NAME",length = 100)
	private String shortName;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="INVESTIGATION_ID", insertable =false, updatable = false)
	private MasInvestigation masInvestigation;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="UOM_ID",insertable =false, updatable = false)
	private MasUom masUnitOfMeasurment;

}
