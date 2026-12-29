package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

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
@Table(name="Mas_Unit")
@Setter @Getter
public class MasUnit {

	@Id
	@SequenceGenerator(name = "MasUnitSequence", sequenceName = "SEQ_MAS_UNIT", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MasUnitSequence")
	@Column(name="Unit_Id")
	private Long unitId;


	@Column(name="Unit_Name")
	private String unitName;
	
	@Column(name="Unit_Code")
	private String unitCode;

	@Column(name="Unit_Address")
	private String unitAddress;
	
	@Column(name = "Status", nullable = false, length = 1)
	private String status;
	
	@Column(name ="Hospital_Id")
	private Long hospitalId;

	@Column(name ="created_by")
	private Long createdBy;

	@CreationTimestamp
	@Column(name="created_date")
	private LocalDateTime createdDate;

	@Column(name="last_chg_by")
	private Long lastChgBy;

	@UpdateTimestamp
	@Column(name="last_chg_date")
	private LocalDateTime lastChgDate;
	
	@JsonIgnore
	@Column(name="IAFAC_Unit_Id")
	private String iafacUnitId;
	
	@JsonIgnore
	@Column(name="MEDNET_UNIT_ID")
	private String mednetUnitId;
	
	@JsonIgnore
	@Column(name="HIS_UNIT_ID")
	private String hisUnitId;


}
