package Ticket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Ticket {

	public void bookTicket() {
		System.out.println("Ticket is confired");
	}
}
