package in.iaf.jwt.resource;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import in.iaf.database.awamss.entity.Users;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Clock;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.impl.DefaultClock;

/**
 * @author Shubham Gupta
 *
 */

@Component
public class JwtTokenUtil implements Serializable {

  static final String CLAIM_KEY_USERNAME = "sub";
  static final String CLAIM_KEY_CREATED = "iat";
  private static final long serialVersionUID = -3301605591108950415L;
  private Clock clock = DefaultClock.INSTANCE;

  @Value("${jwt.signing.key.secret}")
  private String secret;

  @Value("${jwt.token.expiration.in.seconds}")
  private Long expiration;
  
  @Value("${jwt.refreshToken.expiration.in.seconds}")
  private Long refTokenExpiration;

  public String getUsernameFromToken(String token) {
    return getClaimFromToken(token, Claims::getSubject);
  }

  public Date getIssuedAtDateFromToken(String token) {
    return getClaimFromToken(token, Claims::getIssuedAt);
  }

  public Date getExpirationDateFromToken(String token) {
    return getClaimFromToken(token, Claims::getExpiration);
  }

  public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
    final Claims claims = getAllClaimsFromToken(token);
    return claimsResolver.apply(claims);
  }

  private Claims getAllClaimsFromToken(String token) {
    return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
  }

  private Boolean isTokenExpired(String token) {
    final Date expiration = getExpirationDateFromToken(token);
    return expiration.before(clock.now());
  }

  private Boolean ignoreTokenExpiration(String token) {
    // here you specify tokens, for that the expiration is ignored
    return false;
  }

  public String generateToken(Users userDetails,List<String> userRoles, long hospitalId, String HospitalName, String HospitalType, String sTokenType) {
    Map<String, Object> claims = new HashMap<>();
    
    claims.put("UserId", userDetails.getUserId());
    claims.put("UserName", userDetails.getLoginName());
    claims.put("HospitalId", hospitalId);
    claims.put("HospitalName", HospitalName);
    claims.put("Roles", userRoles);
    claims.put("HospitalType",HospitalType);
    return doGenerateToken(claims, userDetails.getUsername(),sTokenType);
  }

  private String doGenerateToken(Map<String, Object> claims, String subject, String sTokenType) {
    final Date createdDate = clock.now();
    final Date expirationDate = calculateExpirationDate(createdDate,sTokenType);

    return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(createdDate)
        .setExpiration(expirationDate).signWith(SignatureAlgorithm.HS512, secret).setHeaderParam("type", "IAFJWT").compact();
  }

  public Boolean canTokenBeRefreshed(String token) {
    return (!isTokenExpired(token) || ignoreTokenExpiration(token));
  }

  public String refreshToken(String token, String sTokenType) {
    final Date createdDate = clock.now();
    final Date expirationDate = calculateExpirationDate(createdDate,sTokenType);

    final Claims claims = getAllClaimsFromToken(token);
    claims.setIssuedAt(createdDate);
    claims.setExpiration(expirationDate);

    return Jwts.builder().setClaims(claims).signWith(SignatureAlgorithm.HS512, secret).compact();
  }

  public Boolean validateToken(String token, ClaimsData claimsData) {
	  //JwtUserDetails user = (JwtUserDetails) userDetails;
	  final String username = getUsernameFromToken(token);
	  return (username.equals(claimsData.getUserName()) && !isTokenExpired(token));
  }

  private Date calculateExpirationDate(Date createdDate, String sTokenType) {
	  if(sTokenType.equalsIgnoreCase("access")) {
		  //System.out.println("createdDate access "+createdDate);
		  Date accessDate = new Date(createdDate.getTime() + expiration * 1000);
		  //System.out.println("test access "+accessDate );
		  return accessDate;
	  }
	  else {
		  //System.out.println("createdDate refresh "+createdDate);
		  Date refreshDate = new Date(createdDate.getTime() + refTokenExpiration * 1000);
		  //System.out.println("test refresh "+refreshDate );
		  return refreshDate;
	  }
  }
  
  public int getHospitalIdFromToken(String token) {
	  Claims claims = getAllClaimsFromToken(token);
	  return (int) claims.get("HospitalId");
  }

  @SuppressWarnings("unchecked")
  public ClaimsData parseToken(String token) {
	  try {
		  Claims body = getAllClaimsFromToken(token);

		  ClaimsData claimsData = ClaimsData.builder()
				  .UserId(((Integer)body.get("UserId")).longValue())
				  .UserName(body.getSubject())
				  .LoginName((String) body.get("UserName"))
				  .HospitalId(((Integer)body.get("HospitalId")).longValue())
				  .HospitalName((String) body.get("HospitalName"))
				  .Roles((List<String>) body.get("Roles"))
				  .HospitalType((String) body.get("HospitalType"))
				  .build();

		  return claimsData;

	  } catch (JwtException | ClassCastException e) {
		  return null;
	  }
  }

}

