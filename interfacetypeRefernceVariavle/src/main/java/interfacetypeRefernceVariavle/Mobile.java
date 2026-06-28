package interfacetypeRefernceVariavle;

import org.springframework.stereotype.Component;

public interface Mobile {

	void ring();
}
@Component
class Realme implements Mobile{
	@Override
	public void ring() {
		System.out.println("Realmi is ringing");
	}
}
