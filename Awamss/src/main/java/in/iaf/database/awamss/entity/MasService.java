package in.iaf.database.awamss.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Naveen Sankhala
 *
 */

@ApiIgnore
@Entity
@Table(name="mas_service")
@Setter @Getter
public class MasService implements Serializable{
	
private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name="Service_Id")
	private Long serviceId;
	
	@Column(name="Service_Name")
	private String serviceName;
	
	@Column(name="Service_Code")
	private String serviceCode;
	
	@Column(name="Status")
	private String status;
	
	@Column(name="Mednet_Service_Id")
	private Long MednetServiceId;
	
	@Column(name="Iafac_Service_Id")
	private Long IafacServiceId;
	
	@Column(name="His_Service_Id")
	private Long HisServiceId;

}
