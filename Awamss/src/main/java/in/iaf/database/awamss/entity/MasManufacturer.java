package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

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
@Table(name="MAS_MANUFACTURER")
public class MasManufacturer implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="MANUFACTURER_ID")
	private Long manufacturerId;

	private String address1;

	private String address2;

	@Column(name="CF_LOCAL_DISTRIBUTOR_ADDRESS1")
	private String cfLocalDistributorAddress1;

	@Column(name="CF_LOCAL_DISTRIBUTOR_ADDRESS2")
	private String cfLocalDistributorAddress2;

	@Column(name="CF_LOCAL_DISTRIBUTOR_NAME")
	private String cfLocalDistributorName;

	@Column(name="CITY_ID")
	private Long cityId;

	@Column(name="CONTACT_PERSON")
	private String contactPerson;

	@Column(name="EMAIL_ID")
	private String emailId;

	@Column(name="FAX_NUMBER")
	private String faxNumber;

	@Column(name="HOSPITAL_ID")
	private Long hospitalId;

	@Column(name="LAST_CHG_BY")
	private String lastChgBy;

	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;

	@Column(name="LAST_CHG_TIME")
	private String lastChgTime;

	@Column(name="LICENCE_NO")
	private String licenceNo;

	@Column(name="MANUFACTURER_CODE")
	private String manufacturerCode;

	@Column(name="MANUFACTURER_NAME")
	private String manufacturerName;

	private String mobileno;

	private String phoneno;

	@Column(name="PIN_CODE")
	private Integer pinCode;

	@Column(name="SALES_TAX_NO")
	private String salesTaxNo;

	@Column(name="STATE_ID")
	private Long stateId;

	private String status;

	private String url;

	//bi-directional many-to-one association to MasStoreItem
	@OneToMany(mappedBy="masManufacturer")
	private List<MasStoreItem> masStoreItems;

	public MasManufacturer() {
	}

	
}