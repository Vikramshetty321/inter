package com.mr360.inter;

public class Mainbook {

	public static void main(String[] args) {
		/*bookingapp b=new ola();
		bookingapp o=new Irctc();
		bookingapp r=new redbus();its important
		b.book();
		o.book();
		r.book();*/
		bookingoffice bf=new bookingoffice();
		bf.bookseat(new redbus());
	}

}
