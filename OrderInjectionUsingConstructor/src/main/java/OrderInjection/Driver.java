package OrderInjection;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.beans.factory.BeanFactory;
public class Driver {

	public static void main(String[] args) {
		BeanFactory f=new
				ClassPathXmlApplicationContext("myConfig.xml");
		//Company c=(Company)f.getBean("myCompany",Company.class);
		Order o=f.getBean("myOrder",Order.class);
		System.out.println(o);
	}
}
