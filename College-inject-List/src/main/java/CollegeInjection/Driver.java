package CollegeInjection;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		BeanFactory f=new
				ClassPathXmlApplicationContext("myConfig.xml");
		College c=f.getBean("myCollege",College.class);
		System.out.println(c);
	}
}
