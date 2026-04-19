package com.akash.employee_management_portal.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;

@SpringBootApplication
public class AppConfig {

	@Bean
	public LocalSessionFactoryBean getSessionFactroy(DataSource datasource) {
		Properties prop = new Properties();
		prop.put("hibernate.show_sql", "true");
		prop.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
		prop.put("hibernate.hbm2ddl.auto", "update");
		LocalSessionFactoryBean lsfb = new LocalSessionFactoryBean();
		lsfb.setDataSource(datasource);
		lsfb.setHibernateProperties(prop);
		lsfb.setPackagesToScan("com.akash.employee_management_portal");
		return lsfb;
	}
	
}
