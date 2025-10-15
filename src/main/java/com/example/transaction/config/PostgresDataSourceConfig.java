package com.example.transaction.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name="txnprocessing.dbms.implementation" ,havingValue="postgres")
public class PostgresDataSourceConfig {
	
    @Value("${txnprocessing.dbms.postgres.url}")
    private String url;

    @Value("${txnprocessing.dbms.postgres.driver}")
    private String driver;

    @Value("${txnprocessing.dbms.postgres.username}")
    private String username;

    @Value("${txnprocessing.dbms.postgres.password}")
    private String password;


    @Bean
    DataSource datasource()
	{
		return DataSourceBuilder.create()
				.driverClassName(driver)
				.url(url)
				.username(username)
				.password(password)
				.build();
	}

}
