package in.iaf.database.awamss.entity;

import java.util.ArrayList;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.validation.constraints.NotNull;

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
public class InvestigationRaiseDetail {
	
	@Id
	private Long appointmentId;
	private ArrayList<Long> onLineInvestigationHis;
	private ArrayList<Long> onLineInvestigationMednet;
	
	@NotNull(message = "is required")
	private ArrayList<Long> offLineInvestigation;
	
	private boolean forwardToDentalMO;
	
}
