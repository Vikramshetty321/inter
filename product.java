package com.mr360.inter;

public class product {
   int id ;
   String name;
   product(int id,String name){
	   this.id=id;
	   this.name=name;
   }
   void productinfo() {
		System.out.println("product name"+id);
		System.out.println("eating food"+name);
   }
   
}
