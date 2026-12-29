package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonFormat;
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
@Table(name="USER_LOG")
@Setter 
@Getter
public class UserLog {

	@JsonIgnore
	@Id
	@Column(name="UserLog_Id")
	@SequenceGenerator(name = "UserLogSequence", sequenceName = "SEQ_USER_LOG", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="UserLogSequence")
	private Long userLogId;
	
	@JsonIgnore
    @NotNull
    @Column(name="User_Id", length = 10)
    private Long userId;
    
    @NotNull
    @Column(name="Ip_Address", length = 15)
    private String ipAddress;
    
    @NotNull
    @Column(name="isLoggedIn")
    private boolean isLoggedIn;
    
    @JsonIgnore
    @Lob
    @Column(name="Refresh_Token")
    private String refreshToken;
    
    @CreationTimestamp
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy hh:mm:ss")
    @Column(name="Logged_InTime")
	private LocalDateTime loggedInTime;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy hh:mm:ss")
    @Column(name="Logged_OutTime")
	private LocalDateTime loggedOutTime;
    
}
