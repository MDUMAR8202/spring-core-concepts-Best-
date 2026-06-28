package Employee_Constructor;

class Mobile{
	
	public void ringing() {
		System.out.println("Mobile is Ringing");
	}
}
public class Person{
	Mobile mobile;
	public void use() {
		mobile.ringing();
		System.out.println("Person using mobile");
	}
	public Person(Mobile mobile) {
		super();
		this.mobile = mobile;
	}
	@Override
	public String toString() {
		return "Person [mobile=" + mobile + "]";
	}
	
}