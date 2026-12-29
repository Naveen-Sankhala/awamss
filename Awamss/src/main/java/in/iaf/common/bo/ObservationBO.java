package in.iaf.common.bo;

import java.util.List;

import in.iaf.database.awamss.entity.ArObservation;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class ObservationBO {

	private long appointmentId;
	private List<ArObservation> arObservationDetails;
	private long approverId;
	private String actionFor;
}
