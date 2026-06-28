package Mobile;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext context=
				new AnnotationConfigApplicationContext(Myconfig.class);
		Mobile m=context.getBean("mobile",Mobile.class);
		m.done();
	}
}
