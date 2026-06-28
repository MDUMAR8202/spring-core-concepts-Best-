package Doctor;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

public interface Doctor {

	void test();
}
@Component
class Nurse implements Doctor{
	@Override
	public void test() {
		System.out.println("Test is Pending");
	}
}
@Component
@Primary
class Customer implements Doctor{
	@Override
	public void test() {
		System.err.println("Test is completed");
	}
}
