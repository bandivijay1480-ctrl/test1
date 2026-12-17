package com.vijay.www.model;

public class User {
	
	private Integer id;
	private String name;
	private String add;
	public User(Integer id, String name, String add) {
		super();
		this.id = id;
		this.name = name;
		this.add = add;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAdd() {
		return add;
	}
	public void setAdd(String add) {
		this.add = add;
	}

}
