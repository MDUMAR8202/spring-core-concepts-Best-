package Doctor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext context=
				new AnnotationConfigApplicationContext(Myconfig.class);
		Department d=context.getBean("department",Department.class);
		d.leave();
	}
}
