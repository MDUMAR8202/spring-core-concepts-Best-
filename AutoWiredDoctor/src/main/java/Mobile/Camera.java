package Mobile;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Camera {

	 public void selfie() {
		 System.out.println("Clicl picture");
	 }
}
@Component
class Mobile{
	@Autowired
	Camera camera;
	public void done() {
		camera.selfie();
		System.out.println("Selfie is done");
	}
}
