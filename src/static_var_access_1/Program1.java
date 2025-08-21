package static_var_access_1;

public class Program1 {
	// static variable
	static int a,b;
	// static block
	static {
		a=10;  // accessing static variable
		b=20;  // accessing static variable
		
		// Error not access into static block of non-static variable
		x=101;       // Not able to access non-static variable
		y=202;       // Not able to access non-static variable
		
	}
	// static method
	static void disp1() {
		System.out.println(a);  // accessing static variable
		System.out.println(b);  // accessing static variable
		
		// Error not access into static block of non-static variable
		System.out.println(x);      // Not able to access non-static variable
		System.out.println(y);      // Not able to access non-static variable
	}
	// Instance varible(non-static variable)
	int x=100,y=200;
	// Instance block(non-static block)
	{
		a=11;  // accessing static variable
		b=22;  // accessing static variable
		x=88;  // accessing non-static variable
		y=99;  // accessing non-static variable
	}
	// Instance method(non-static method)
	void disp2() {
		System.out.println(a);  // accessing static variable
		System.out.println(b);  // accessing static variable
		System.out.println(x);  // accessing non-static variable
		System.out.println(y);  // accessing non-static variable
	}
	// Constructor
	Program1(){
		a=1111;  // accessing static variable
		b=2222;  // accessing static variable
		x=8888;  // accessing non-static variable
		y=9999;  // accessing non-static variable
	}
	
	public static void main(String[] args) {
		Program1.disp1();
		Program1 p1=new Program1();
		p1.disp2();

	}

}
