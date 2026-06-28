package Employee_Constructor;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		BeanFactory f=new
				ClassPathXmlApplicationContext("myConfig.xml");
		Employee e=f.getBean("myEmp",Employee.class);
		System.out.println(e);
	}
}

