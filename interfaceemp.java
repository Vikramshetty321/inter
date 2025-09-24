package com.mr360.inter;
public interface  interfaceemp {
	public static final int id =10;
	void work();
	default void eat()
	{
	System.out.println("eating food");
	}
	static void sleep() {
		System.out.println("sleeping");
		
	}
	

}
