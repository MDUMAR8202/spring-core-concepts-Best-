package springcore;

import java.util.Map;

public class Order {

	int orderid;
	double totalAmount;
	String orderDate;
	Map<Integer,Integer> pid;
	Map<Integer ,String> products;
	public Order(int orderid, double totalAmount, String orderDate, Map<Integer, Integer> pid,
			Map<Integer, String> products) {
		super();
		this.orderid = orderid;
		this.totalAmount = totalAmount;
		this.orderDate = orderDate;
		this.pid = pid;
		this.products = products;
	}
	@Override
	public String toString() {
		return "Order [orderid=" + orderid + ", totalAmount=" + totalAmount + ", orderDate=" + orderDate + ", pid="
				+ pid + ", products=" + products + "]";
	}
	
	
}
