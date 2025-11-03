
public class CE003 extends Module {				 //class is a subclass of Module
	private double[] hw = new double[4];
	private double exam;						//sets the new attributes
	private double average;
	
	public CE003() {
		super("CE003",2);					//sets the values for the attributes of the super class
	}
	
	public void setExam(double mark) {		//setter method for exam mark attribute
		exam = mark;
	}
	
	public void setHW(int x, double hwMark) {	//setter method for each homework marks	
		hw[x] = hwMark;	
	}
	
	public void setAverage() {
		this.average = (hw[0] + hw[1] + hw[2] + hw[3]) / 4;	 //setter method which calculates and sets the average homework mark attribute
	}
	
	public double getAverage() {							//getter method for average attribute
		this.setAverage();
		return this.average;
	}
	
	public double getExam() {					//getter method for exam mark attribute
		return exam;	
	}
	
	@Override								//overrides the method to calculate the final mark for this module
	public void calculateFinal() {
		setAverage();						//sets the average homework mark so it can be used to calculate the final mark
		double finalMark = (this.average*0.4)+(exam*0.6);			//calculates the final mark using the exam mark with weight of 60% and the average homework mark with weight of 40%
		setFinal(finalMark);			//final mark is set
	}
	
	

}
