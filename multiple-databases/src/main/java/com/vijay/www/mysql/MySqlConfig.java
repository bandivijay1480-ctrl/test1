package com.vijay.www.mysql;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.boot.jpa.autoconfigure.JpaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
 basePackages = "com.vijay.www.mysql", // your MySQL repository package
 entityManagerFactoryRef = "mysqlEntityManagerFactory",
 transactionManagerRef = "mysqlTransactionManager"
)
public class MySqlConfig {
	
 @Bean
 @ConfigurationProperties(prefix = "spring.datasource.mysql")
 public DataSourceProperties mysqlDataSourceProperties() {
 return new DataSourceProperties();
 }
 
 @Bean
 public DataSource mysqlDataSource() {
 return mysqlDataSourceProperties()
 .initializeDataSourceBuilder()
 .build();
 }
 
 @Bean
 public EntityManagerFactoryBuilder entityManagerFactoryBuilder(
         JpaProperties jpaProperties) {

     return new EntityManagerFactoryBuilder(
             new HibernateJpaVendorAdapter(),
             dataSource -> jpaProperties.getProperties(),
             null
     );
 }

 @Bean
 public LocalContainerEntityManagerFactoryBean mysqlEntityManagerFactory(
 EntityManagerFactoryBuilder builder) {
	 
 Map<String, Object> properties = new HashMap<>();
 properties.put("hibernate.hbm2ddl.auto", "update");
 properties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
 
 return builder.dataSource(mysqlDataSource()).packages("com.vijay.www.entity").persistenceUnit("mysql").properties(properties) .build();
 }
 
 @Bean
 public PlatformTransactionManager mysqlTransactionManager(
 @Qualifier("mysqlEntityManagerFactory") EntityManagerFactory factory) {
	 
 return new JpaTransactionManager(factory);
 
 }
}
