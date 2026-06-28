package Doctor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class Department {

	@Autowired
	@Qualifier(value="customer ")
	Doctor dept;
	public void leave() {
		dept.test();
		System.out.println("Leave the hospitals");
	}
}
