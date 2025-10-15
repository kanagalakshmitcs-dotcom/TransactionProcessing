package com.example.transaction.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name="txnprocessing.dbms.implementation",havingValue="h2")
public class H2DataSourceConfig {
	
	@Value("${txprocessing.dbms.h2.url}")
	private String url;
	
	@Value("${txprocessing.dbms.h2.driver}")
	private String driver;
	
	@Value("${txprocessing.dbms.h2.username}")
	private String username;
	
	@Value("${txprocessing.dbms.h2.password}")
	private String password;
	
	@Bean
	DataSource datasource()
	{
		return DataSourceBuilder.create()
				 .url(url)
				 .driverClassName(driver)
				 .username(username)
				 .password(password)
				 .build();
	}

}
