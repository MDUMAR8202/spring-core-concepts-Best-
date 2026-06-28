package jsp.Laptop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component(value="myLaptop")
public class Laptop {

	@Value(value="101")
	int id;
	@Value(value="340000.0")
	double price;
	@Value(value="Hp")
	String name;
	@Override
	public String toString() {
		return "Laptop [id=" + id + ", price=" + price + ", name=" + name + "]";
	}

}
