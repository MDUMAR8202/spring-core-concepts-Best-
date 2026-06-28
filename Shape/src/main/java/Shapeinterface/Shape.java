package Shapeinterface;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

public interface Shape {
	
	void shape();
}@Component
class Square implements Shape{
	@Override
	public void shape() {
		System.out.println("3 sides");
	}
}@Component
class Triangle implements Shape{
	
	@Override
	public void shape() {
		System.out.println("4 sides");
	}
}
