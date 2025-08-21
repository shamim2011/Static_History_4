package static_histo_1;

public class Professor {
	static String univName="KODNEST";  // static variable
	static int totalProf=0;			  // static variable
	int profId;                       // non-static variable
	String sub;                       // non-static variable
	// static block
	static{    
		System.out.println("Wellcome to the "+univName+" University");
	}
	// non-static block
	{
		totalProf+=1;
		profId=totalProf;
		System.out.println("Hiring the new Professor");
	}
	// static method
	public static int gettotalProf(){ // static method
		return totalProf;
	}
	// non-static method
	public void tech() {
		System.out.println("Professor id "+profId+" is teaching "+sub);
	}
	// constructor
	public Professor(String sub) {
		this.sub=sub;
	}
	// Main method
	public static void main(String[] args) {
		System.out.println("Total Professor at start "+Professor.gettotalProf());
		System.out.println("--------------");
		Professor p1=new Professor("JAVA");
		p1.tech();
		Professor p2=new Professor("SQL");
		p2.tech();
		System.out.println("--------------");
		Professor p3=new Professor("HTML");
		p3.tech();
		System.out.println("--------------");
		System.out.println("Total professor now "+Professor.gettotalProf());
	}

}
