package OrderInjection;

import java.util.Map;

public class Order {

	int oid;
	double amount;
	String oDate;
	Map<Integer,Integer>pid;
	Map<Integer,String>product;
	public Order(int oid, double amount, String oDate, Map<Integer, Integer> pid, Map<Integer, String> product) {
		super();
		this.oid = oid;
		this.amount = amount;
		this.oDate = oDate;
		this.pid = pid;
		this.product = product;
	}
	@Override
	public String toString() {
		return "Order [oid=" + oid + ", amount=" + amount + ", oDate=" + oDate + ", pid=" + pid + ", product=" + product
				+ "]";
	}
	
	
}
