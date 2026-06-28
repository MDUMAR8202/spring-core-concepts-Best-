package BeanAnnotaion;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext context=
				new AnnotationConfigApplicationContext(Myconfig.class);
		Object p=context.getBean("getObject",Object.class);
		System.out.println(p);
	}
}
