package in.iaf.configuration;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * @author Shubham Gupta
 *
 */

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
  entityManagerFactoryRef = "medEntityManagerFactory",
  transactionManagerRef = "medTransactionManager",
  basePackages = { "in.iaf.database.mednet.repo" }
)
public class MednetDbConfig {

	@Bean(name = "medDataSource")
	@ConfigurationProperties(prefix = "mednet.datasource")
	public DataSource dataSource() {
		return DataSourceBuilder.create().build();
	}

	@Bean(name = "medEntityManagerFactory")
	public LocalContainerEntityManagerFactoryBean 
	barEntityManagerFactory(
			EntityManagerFactoryBuilder builder,
			@Qualifier("medDataSource") DataSource dataSource
			) {
		return
				builder
				.dataSource(dataSource)
				.packages("in.iaf.database.mednet.entity")
				.persistenceUnit("mednet")
				.build();
	}
	@Bean(name = "medTransactionManager")
	public PlatformTransactionManager barTransactionManager(
			@Qualifier("medEntityManagerFactory") EntityManagerFactory
			medEntityManagerFactory
			) {
		return new JpaTransactionManager(medEntityManagerFactory);
	}

}
