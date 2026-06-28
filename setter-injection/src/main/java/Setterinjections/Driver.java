package Setterinjections;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.beans.factory.BeanFactory;
public class Driver {

	public static void main(String[] args) {
		BeanFactory f=new
				ClassPathXmlApplicationContext("myConfig.xml");
		Student s=(Student)f.getBean("Student");
//		Student s=f.getBean("Student" ,Student.class);
		System.out.println(s);
	}
}
