package Bankinjections;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.beans.factory.BeanFactory;
public class Driver {

	public static void main(String[] args) {
		BeanFactory f=new
				ClassPathXmlApplicationContext("myConfig.xml");
		//Bank b=(Bank)f.getBean("myBank");
		Bank b=f.getBean("myBank",Bank.class);
		b.block();
	}
}
