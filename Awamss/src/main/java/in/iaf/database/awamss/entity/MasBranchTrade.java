package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name="MAS_BRANCH_TRADE")
@Setter @Getter
public class MasBranchTrade implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name="BT_ID")
	private Long btId;
	
	@Column(name = "BT_CODE")
	private String btCode;
	
	@Column(name = "BT_NAME")
	private String btName;
	
    @Column(name = "AviationStatus")
	private String aviationStatus;
    
    @Column(name = "Stream")
	private String stream;
    
    @Column(name = "TradeGroup")
	private String tradeGroup;
    
    @Column(name = "TradeType")
	private String tradeType;
    
    @JsonIgnore
	@Column(name = "Status")
	private String status;
    
    @Column(name = "Last_Chg_By")
	private Long lastChgBy;
	
	@UpdateTimestamp
	@Column(name="LAST_CHG_DATE")
	private LocalDateTime lastChgDate;
	
	@Column(name = "IAFAC_TradeId")
	private String iafacTradeId;
    
    @Column(name="HIS_ID")
    private Long    hisId;
    
    @Column(name="MEDNET_ID")
    private Long     mednetId;
	

}
