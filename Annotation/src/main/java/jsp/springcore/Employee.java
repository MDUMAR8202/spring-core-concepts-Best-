package jsp.springcore;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {

	@Value(value="12")
	int id;
	@Value(value="3.4")
	double d;
	@Value(value="Smith")
	String name;
	@Override
	public String toString() {
		return "Employee [id=" + id + ", d=" + d + ", name=" + name + "]";
	}
	
	
}
