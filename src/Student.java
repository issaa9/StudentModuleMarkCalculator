import java.text.DecimalFormat;

public class Student {
	private int ID;
	private String firstName;
	private String lastName;
	private CW001 cw001;		//creating all attributes including ID, both names, and three modules
	private EX002 ex002;
	private CE003 ce003;
	
	public Student(int ID,String firstName,String lastName,CW001 cw001,EX002 ex002,CE003 ce003 ) {
		this.ID = ID;
		this.firstName = firstName;
		this.lastName = lastName;
		this.cw001 = cw001;					//setting all the attributes
		this.ex002 = ex002;
		this.ce003 = ce003;

	}
	
	public void setID(int ID) {  		//setter method for ID attribute
		this.ID = ID;
	}
	
	public void setFirstName(String firstName) {			//setter method for first name attribute
		this.firstName = firstName;
	}
	
	public void setLastName(String lastName) {				//setter method for last name attribute
		this.lastName = lastName;
	}
	
	public void setCW001(CW001 cw001) {						//setter method for first module attribute
		this.cw001 = cw001;
	}
	
	public void setEX002(EX002 ex002) {					//setter method for second module attribute
		this.ex002 = ex002;
	}
	
	public void setCE003(CE003 ce003) {					//setter method for third module attribute
		this.ce003 = ce003;
	}
	
	public int getID() {							//getter method for ID  attribute
		return this.ID;
	}
	
	public String getFirstName() {					//getter method for first name  attribute
		return this.firstName;
	}
	
	public String getLastName() {					//getter method for last name  attribute
		return this.lastName;
	}
	
	public CW001 getCW001() {					//getter method for first module attribute
		return this.cw001;
	}
	
	public EX002 getEX002() {					//getter method for second module attribute
		return this.ex002;
	}
	
	public CE003 getCE003() {					//getter method for third module attribute
		return this.ce003;
	}
	
	DecimalFormat df = new DecimalFormat("#.00");	/*creates a format for the average marks and final marks to make sure they are always 2 decimal places so they fit in the row*/
	
	//method to print marks for each individual module based on the users choice from the main class
	public void printModuleMarks(String moduleName) {
		//if CW001 is chosen it will print each student's name,surname,average homework marks,project mark and final mark for CW001.
		if (moduleName.equals("CW001")) {
			System.out.println(this.getFirstName() + "\t" + this.getLastName() + "  \t" + df.format(this.cw001.getAverage()) + "%" + "\t" + this.cw001.getProject() + "%" + "\t" + df.format(this.cw001.getFinal()) + "%");
		}
		//if EX002 is chosen it will print each student's name,surname,and final mark for EX002 which is the same as the exam mark.
		else if (moduleName.equals("EX002")) {
			System.out.println(this.getFirstName() + "\t" + this.getLastName() + "  \t" + this.ex002.getFinal() + "%");
		}
		//if CE003 is chosen it will print each student's name,surname,average homework marks,exam mark and final mark for CE003.
		else if (moduleName.equals("CE003")) {
			System.out.println(this.getFirstName() + "\t" + this.getLastName() + "  \t" + df.format(this.ce003.getAverage()) + "%" + "\t" + this.ce003.getExam() + "%" + "\t" + df.format(this.ce003.getFinal()) + "%");
		}
	}
	
	//method to print all final marks for all three modules
	public void printAllModuleMarks() {
		System.out.println(this.getFirstName() + "\t  " + this.getLastName() + "  \t" + df.format(this.cw001.getFinal()) + "%" + "\t" + df.format(this.ex002.getFinal()) + "%" + "\t" + df.format(this.ce003.getFinal()) + "%");
	} //prints each student's name, surname, CW001 final mark, EX002 final mark, and CE003 final mark.

}
