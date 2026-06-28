package MapInjection;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;
 
public class Driver {

	public static void main(String[] args) {
		BeanFactory f=new
				ClassPathXmlApplicationContext("myConfig.xml");
		Restaurant res=f.getBean("myRes",Restaurant.class);
		System.out.println(res);
	}
}