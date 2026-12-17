package com.vijay.www.oracle;
import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
 basePackages = "com.vijay.www.oracle",
 entityManagerFactoryRef = "oracleEntityManagerFactory",
 transactionManagerRef = "oracleTransactionManager"
)
public class OracleConfig {
 @Bean
 @ConfigurationProperties(prefix = "spring.datasource.oracle")
 public DataSourceProperties oracleDataSourceProperties() {
 return new DataSourceProperties();
 }
 @Bean
 public DataSource oracleDataSource() {
 return oracleDataSourceProperties()
 .initializeDataSourceBuilder()
 .build();

 }
 @Bean
 public LocalContainerEntityManagerFactoryBean oracleEntityManagerFactory(
 EntityManagerFactoryBuilder builder) {
 Map<String, Object> properties = new HashMap<>();
 properties.put("hibernate.hbm2ddl.auto", "update");
 properties.put("hibernate.dialect", "org.hibernate.dialect.OracleDialect");
 return builder
 .dataSource(oracleDataSource()) 
 .packages("com.vijay.www.entity") 
 .persistenceUnit("oracle") 
 .properties(properties)
 .build();
 }
 @Bean
 public PlatformTransactionManager oracleTransactionManager(
 @Qualifier("oracleEntityManagerFactory") EntityManagerFactory factory) {
 return new JpaTransactionManager(factory);
 }
}