package jsp.Laptop;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {


	public static void main(String[] args) {
		ApplicationContext context=new
				AnnotationConfigApplicationContext(Myconfig.class);
		Laptop l=context.getBean("myLaptop",Laptop.class);
		System.out.println(l);
	}
}
