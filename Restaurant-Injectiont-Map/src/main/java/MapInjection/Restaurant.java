package MapInjection;

import java.util.Map;

public class Restaurant {
	
	private String name;
	private String location;
	private Map<Integer,String> dishes;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Map<Integer, String> getDishes() {
		return dishes;
	}
	public void setDishes(Map<Integer, String> dishes) {
		this.dishes = dishes;
	}
	@Override
	public String toString() {
		return "Restaurant [name=" + name + ", location=" + location + ", dishes=" + dishes + "]";
	}
	
}
	
