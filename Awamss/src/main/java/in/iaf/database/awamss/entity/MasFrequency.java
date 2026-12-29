package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;

/**
 * The persistent class for the MAS_FREQUENCY database table.
 * 
 */
@Entity
@Setter @Getter
@Table(name = "MAS_FREQUENCY")
public class MasFrequency implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "FREQUENCY_ID")
	private Long frequencyId;

	@JsonIgnore
	@Column(name = "FREQUENCY_CODE")
	private String frequencyCode;

	@Column(name = "FREQUENCY_NAME")
	private String frequencyName;
	
	@JsonIgnore
	private String status;
	
	@JsonIgnore
	@Column(name = "LAST_CHG_BY")
	private Long lastChgBy;
	
	@JsonIgnore
	@Column(name = "LAST_CHG_DATE")
	private Date lastChgDate;

	public MasFrequency() {
	}



}