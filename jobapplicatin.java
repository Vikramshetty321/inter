package com.mr360.inter;
class jobapplication {
	String name;
	long mob;
	String email;
	short pincode;
	int qual;
	String skill;
	
//	System.out.println("enter the name");
	jobapplication(String name,long mob,String email,short pincode,int qual,String skill)
	{
		this.name=name;
		this.mob=mob;
		this.email=email;
		this.pincode=pincode;
		this.qual=qual;
		this.skill=skill;
	}
	jobapplication(String name,long mob,String email)
	{
		this.name=name;
		this.mob=mob;
		this.email=email;
	}
	jobapplication(String name,long mob,String email,short pincode,int qual)
	{
		this.name=name;
		this.mob=mob;
		this.email=email;
		this.pincode=pincode;
		this.qual=qual;
	}
	jobapplication(String name,long mob,String email,short pincode,String skill)
	{
		this.name=name;
		this.mob=mob;
		this.email=email;
		this.pincode=pincode;
		this.skill=skill;	
	}
	jobapplication(String name,long mob,String email,int qual,String skill)
	{
		this.name=name;
		this.mob=mob;
		this.email=email;
		this.qual=qual;
		this.skill=skill;
	}
	
	void display()
	{
		System.out.println("enter the name"+name);
		System.out.println("enter the mob"+mob);
		System.out.println("enter the email"+email);
		System.out.println("enter the pincode"+pincode);
		System.out.println("enter the qual"+qual);
		System.out.println("enter the skill"+skill);
	}
	
	

}