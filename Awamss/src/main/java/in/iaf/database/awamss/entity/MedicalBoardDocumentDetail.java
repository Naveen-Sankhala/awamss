package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.CreationTimestamp;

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
@Setter @Getter
@Table(name = "MEDICAL_BOARD_DOC_DETAIL")
public class MedicalBoardDocumentDetail {
	
	@Id
	@SequenceGenerator(name = "MBRDocumentDetail", sequenceName = "SEQ_MEDICAL_BOARD_DOC_DETAIL", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MBRDocumentDetail")
	private Long id;
	
	@Column(name = "APPOINTMENT_ID")
	private Long appointmentId;
	
	@NotNull
	@Column(name="FILE_NAME")
	private String fileName;
	
	@NotNull
	@Column(name="Doc_Id")
	private Long docId;
	
	@JsonIgnore
	@Column(name="CREATED_BY")
	private Long createdBy;

	@JsonIgnore
	@CreationTimestamp
	@Column(name="CREATED_DATE")
	private LocalDateTime createdDate;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="APPOINTMENT_ID", insertable =false, updatable = false)
	private AppointmentRegister appointmentRegister;
	
	@OneToOne
	@JoinColumn(name="Doc_Id", insertable =false, updatable = false)
	private MasDocuments masDocuments;

}
