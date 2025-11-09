package com.project.crms;

import java.util.HashMap;

import java.util.Map;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.ServiceRegistry;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.project.crms.model.Bill;
import com.project.crms.model.Client;
import com.project.crms.model.Payment;
import com.project.crms.model.PricingDetail;
import com.project.crms.model.Region;
import com.project.crms.model.Resource;
import com.project.crms.model.ResourceAllocation;
import com.project.crms.model.ResourceType;
import com.project.crms.model.Role;
import com.project.crms.model.StateRegionMapping;
import com.project.crms.model.UsageLog;
import com.project.crms.model.User;

@SpringBootApplication
public class CrmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrmsApplication.class, args);
	}

	@Bean
	public SessionFactory getSessionFactory() {
		Map<String, Object> settings = new HashMap<>();
		
		 settings.put("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
	     settings.put("hibernate.connection.url", "jdbc:mysql://localhost:3306/crms");
	     settings.put("hibernate.connection.username", "root");
	     settings.put("hibernate.connection.password", "Mohitjain@2602");

	     settings.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
	     settings.put("hibernate.dialect.storage_engine", "innodb");
		 settings.put("hibernate.hbm2ddl.auto", "update");
	     settings.put("hibernate.show-sql", "true");
	     
	     ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
	    		 .applySettings(settings)
	    		 .build();	
	     MetadataSources metaDataSources = new MetadataSources(serviceRegistry);
	     metaDataSources.addPackage("com.project.crms.model");
	     metaDataSources.addAnnotatedClass(User.class);
		 metaDataSources.addAnnotatedClass(Client.class);
		 metaDataSources.addAnnotatedClass(Role.class);
		 metaDataSources.addAnnotatedClass(StateRegionMapping.class);
		 metaDataSources.addAnnotatedClass(Region.class);
		 metaDataSources.addAnnotatedClass(Resource.class);
		 metaDataSources.addAnnotatedClass(ResourceType.class);
		 metaDataSources.addAnnotatedClass(PricingDetail.class);
		 metaDataSources.addAnnotatedClass(ResourceAllocation.class);
		 metaDataSources.addAnnotatedClass(Bill.class);
		 metaDataSources.addAnnotatedClass(UsageLog.class);
		 metaDataSources.addAnnotatedClass(Payment.class);
	     Metadata metaData = metaDataSources.buildMetadata();
	     
	     return metaData.getSessionFactoryBuilder().build();
	
	}
}
