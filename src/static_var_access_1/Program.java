package static_var_access_1;

public class Program {
	// static variable
	static int a,b;
	// static block
	static {
		a=10;
		b=20;
	}
	// static method
	static void disp1() {
		System.out.println(a);
		System.out.println(b);
	}
	// Instance varible(non-static variable)
	int x=10,y=20;
	// Instance block(non-static block)
	{
		x=88;
		y=99;
	}
	// Instance method(non-static method)
	void disp2() {
		System.out.println(x);
		System.out.println(y);
	}
	// Constructor
	Program(){
		x=8888;
		y=9999;
	}
	public static void main(String args[]) {
		Program.disp1();
		Program p1=new Program();
		p1.disp2();
	}
}
