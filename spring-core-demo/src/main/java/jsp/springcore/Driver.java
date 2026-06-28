package jsp.springcore;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		BeanFactory factory = new ClassPathXmlApplicationContext("myConfig.xml");
		Person p=(Person)factory.getBean("myPerson");
		System.out.println(p);
		System.err.println("..........");
		Person p1=factory.getBean("myPerson",Person.class);
		System.out.println(p1);
		System.out.println("...............");
		Employee e=(Employee)factory.getBean("paidEmployee",Employee.class);
		System.out.println(e);
		System.out.println(",,,,,,,,,,,,,,,,");
		Employee e1=(Employee)factory.getBean("paidEmployee");
		System.out.println(e1);
		System.out.println("....................");
		Student s=factory.getBean("mcaStudent",Student.class);
		System.out.println(s);

	}
}
