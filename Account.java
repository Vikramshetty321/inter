package com.mr360.inter;

public class Account {
	private String name;
	private double bal;
	
	public String getname()
	{
		return this.name;
	}
	public double getbal()
	
	{
		return this.bal;
	}
	public void setname(String name)
	{
		this.name=name;
	}
	public void setbal(double bal)
	{
		this.bal=this.bal+bal;
	}
	
}
