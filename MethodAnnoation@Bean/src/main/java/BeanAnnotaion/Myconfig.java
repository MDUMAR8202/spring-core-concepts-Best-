package BeanAnnotaion;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan(basePackages="BeanAnnotaion")
public class Myconfig {

	@Bean
	public Product getProduct() {
		return new Product();
	}
	@Bean
	@Qualifier
	public Object getObject() {
		return new Object();
	}
}
