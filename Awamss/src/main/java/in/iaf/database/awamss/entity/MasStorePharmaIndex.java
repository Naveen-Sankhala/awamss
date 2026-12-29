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
@Table(name="MAS_STORE_PHARMA_INDEX")
public class MasStorePharmaIndex implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="PHARMA_INDEX_ID")
	private Long pharmaIndexId;

	@Column(name="LAST_CHG_BY")
	private Integer lastChgBy;

	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;

	@Column(name="PHARMA_INDEX_NAME")
	private String pharmaIndexName;

	private String status;

	@OneToMany(mappedBy="masStorePharmaIndex")
	private List<MasStoreItemGeneric> masStoreItemGenerics;

	public MasStorePharmaIndex() {
	}

	}