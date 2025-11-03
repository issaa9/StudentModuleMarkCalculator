
public class CW001 extends Module {      //class is a subclass of Module
	private double[] hw = new double[3];
	private double project;					//sets the new attributes for the class
	private double average;
	
	public CW001() {
		super("CW001", 0);					//sets the values for the attributes of the super class
	}
	
	public void setProject(double projectMark) {    //setter method for project mark attribute
		project = projectMark;
	}
	
	public void setHW(int i, double mark) {			//setter method for each homework mark
		hw[i] = mark;	
	}
	
	public void setAverage() {
		this.average = (hw[0] + hw[1] + hw[2]) / 3;			//setter method for average mark attribute which calculates the average of all homework marks
	}
	
	public double getAverage() {
		this.setAverage();
		return this.average;
	}
	
	public double getProject() {					//getter method for project mark attribute
		return this.project;	
	}
	
	@Override
	public void calculateFinal() {					//overrides the method to calculate the final mark for this module
		setAverage();
		double finalMark = (this.average*0.5)+(project*0.5);  //calculates the final mark using the average homework mark and project mark and weighting them 50% each
		setFinal(finalMark);              //sets the final mark attribute using the setter method from the superclass
	}

}
