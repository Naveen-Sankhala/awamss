package in.iaf.jwt.resource;

import java.net.SocketException;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutFilter;
import org.springframework.web.cors.CorsConfiguration;

import in.iaf.configuration.FilterChainExceptionHandler;

/**
 * @author Shubham Gupta
 *
 */

@Configuration
@EnableWebSecurity
@EnableAspectJAutoProxy
@EnableCaching
@EnableGlobalMethodSecurity(
		prePostEnabled = true,
		securedEnabled = true,
		jsr250Enabled = true)
public class JWTWebSecurityConfig extends WebSecurityConfigurerAdapter {
	
    @Autowired
    private JwtUnAuthorizedResponseAuthenticationEntryPoint jwtUnAuthorizedResponseAuthenticationEntryPoint;

    @Autowired
    private JwtTokenAuthorizationOncePerRequestFilter jwtAuthenticationTokenFilter;
    
    @Autowired
    private FilterChainExceptionHandler filterChainExceptionHandler;
    
    @Autowired
    private UserDetailsMapper userDetailsContextMapper;
    
    @Value("${jwt.get.token.uri}")
    private String authenticationPath;
    
    @Value("${jwt.logout.token.uri}")
    private String logoutPath;
    
    @Value("${jwt.refresh.token.uri}")
    private String refreshPath;
    
    @Value("${spring.ldap.urls}")
	private String ldapUrl;
    
    @Value("${ldap.domain}")
    private String ldapDomain;
    
    @Value("${angular.corss.url}")
    private String corssUrl;
    
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Autowired
    public void configureGlobalSecurity(AuthenticationManagerBuilder auth) throws Exception {

    	try {			
    		auth.authenticationProvider(authProvider());
    	} catch (SocketException e) {
    		e.printStackTrace();
    	}
    }

   /* @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {

//    	auth .ldapAuthentication() .userDnPatterns("uid={0},ou=people")
//    	.groupSearchBase("ou=groups") .contextSource(contextSource())
//    	.passwordCompare() //.passwordEncoder(passwordEncoderBean())
//    	.passwordAttribute("userPassword");

    	try {
    		auth.authenticationProvider(authProvider());
    	}catch (SocketException e) {
    		e.printStackTrace();
    	}
    }*/
    
    @Bean
    public ActiveDirectoryLdapAuthenticationProvider authProvider() throws Exception{
    	
    	ActiveDirectoryLdapAuthenticationProvider provider= new ActiveDirectoryLdapAuthenticationProvider(ldapDomain, ldapUrl,true);
    	provider.setSearchFilter("(&(objectClass=user)(sAMAccountName={0}))");
		provider.setConvertSubErrorCodesToExceptions(true);
		provider.setUseAuthenticationRequestCredentials(true);
		provider.setUserDetailsContextMapper(userDetailsContextMapper);
		return provider;
    }
    
    public UserDetailsMapper getUserDetailsContextMapper() {
    	return userDetailsContextMapper;
    }
    
    public void setUserDetailsContextMapper(UserDetailsMapper userDetailsContextMapper) {
    	this.userDetailsContextMapper= userDetailsContextMapper;
    }
    
    @Bean
    public AuthenticationManager customAuthenticationManager() throws Exception{
    	return super.authenticationManager();
    }
    
    
    /*@Bean
    public PasswordEncoder passwordEncoderBean() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DefaultSpringSecurityContextSource contextSource() {
        return  new DefaultSpringSecurityContextSource(
                Collections.singletonList(ldapUrl), ldapBaseDn);
    }*/
    
    @Bean
    public CorsConfiguration corsConfiguration() {
    	
    	CorsConfiguration config= new CorsConfiguration();
    	config.setAllowCredentials(true);
    	config.setAllowedOrigins(Arrays.asList(corssUrl));
    	config.setAllowedHeaders(Arrays.asList("*"));
    	config.setAllowedMethods(Arrays.asList("OPTIONS","GET","PUT","POST","DELETE"));
    	
    	return config;
    }

    @Override
    protected void configure(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
            .csrf().disable()
            .cors().configurationSource(request -> new CorsConfiguration().combine(corsConfiguration())).and()
            .exceptionHandling().authenticationEntryPoint(jwtUnAuthorizedResponseAuthenticationEntryPoint).and()
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
            .authorizeRequests()
            .anyRequest().authenticated();

        httpSecurity
	        .addFilterBefore(filterChainExceptionHandler, LogoutFilter.class)
	        .addFilterBefore(jwtAuthenticationTokenFilter, UsernamePasswordAuthenticationFilter.class);
       
       httpSecurity
            .headers()
            .frameOptions().sameOrigin()  //H2 Console Needs this setting
            .cacheControl(); //disable caching
    }
    
    @Override
    public void configure(WebSecurity webSecurity) throws Exception {
        webSecurity
            .ignoring()
            .antMatchers(
                HttpMethod.POST,
                authenticationPath
            )
            .antMatchers(HttpMethod.OPTIONS, "/**")
            .and()
            .ignoring()
            .antMatchers(
                HttpMethod.GET,
                "/share/**" //Other Stuff You want to Ignore
            )
            .and()
            .ignoring()
            .antMatchers(
                HttpMethod.POST,
                logoutPath
            )
            .and()
            .ignoring()
            .antMatchers(
                HttpMethod.POST,
                refreshPath
            )
            .antMatchers(HttpMethod.OPTIONS, "/**")
            .and()
            .ignoring().antMatchers(AUTH_WHITELIST);
    }
    
    private static final String[] AUTH_WHITELIST = {
            "/swagger-resources/**",
            "/swagger-ui.html",
            "/v2/api-docs",
            "/webjars/**",
            "/configuration/**",
            "/swagger-ui/**",
            "/sysAdmin/**"
    };
}

