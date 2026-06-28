package Setterinjections;

import java.util.List;

public class Company {

	private int id;
	private String name;
	private String website;
	private List<String> branches;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getWebsite() {
		return website;
	}
	public void setWebsite(String website) {
		this.website = website;
	}
	public List<String> getBranches() {
		return branches;
	}
	public void setBranches(List<String> branches) {
		this.branches = branches;
	}
	@Override
	public String toString() {
		return "Company [id=" + id + ", name=" + name + ", website=" + website + ", branches=" + branches + "]";
	}
	
}
