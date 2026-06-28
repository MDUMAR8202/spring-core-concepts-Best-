package CollegeInjection;

import java.util.List;

public class College {

	private int cid;
	private String name;
	private List<String>dept;
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<String> getDept() {
		return dept;
	}
	public void setDept(List<String> dept) {
		this.dept = dept;
	}
	@Override
	public String toString() {
		return "College [cid=" + cid + ", name=" + name + ", dept=" + dept + "]";
	}
	
}
