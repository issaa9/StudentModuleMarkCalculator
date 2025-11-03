
public abstract class Module {     //abstract class so it can have an abstract method
	private String name;
	private int status;            //defines the attributes for name status and final mark of each module
	private double finalMark;
	
	public Module(String name, int status) {
		this.name = name;						//constructor method sets the name and status attributes
		this.status = status;
	}
	
	public void setFinal(double mark) {			//setter method for final mark attribute
		this.finalMark = mark;
	}
	
	public String getName() {					//getter method for name attribute
		return this.name;
	}
	
	public int getStatus() {					//getter method for status attribute
		return this.status;
	}
	
	public double getFinal() {				//getter method for final mark attribute
		return this.finalMark;
	}
	
	public void printFinal() {					//method to print the final mark attribute
		System.out.println(this.finalMark);
	}
	
	public abstract void calculateFinal();      //abstract method which can be overriden in sub classes
	

}
