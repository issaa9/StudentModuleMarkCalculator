
public class EX002 extends Module {			//class is a subclass of Module
	private double exam;				//sets the new attribute for the class
	
	public EX002() {
		super("EX002", 1);				//sets the values for the attributes of the super class
	}
	
	public void setExam(double mark) {			//setter method for exam attribute
		this.exam = mark;
	}
	
	
	@Override								//overrides the method to calculate the final mark for this module
	public void calculateFinal() {		
		setFinal(this.exam);					//sets the final mark for this module as the exam mark
	}
}
