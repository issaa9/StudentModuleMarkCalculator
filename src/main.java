import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner stdin = new Scanner(System.in);
		System.out.println("Enter the number of students: ");  //gets input for number of students
		int studentNo = stdin.nextInt();
		System.out.println(" ");
		System.out.println(" ");
		//get the number of students as an input from the user
		
		Student [] studentDetails = new Student [studentNo];       //creates the array of students which size is dtermined by the studentNo
		// create an array of Student objects called studentDetails and make it the size of the number of students
		
		for (int i=0; i < studentNo; i++) {          //iterate for every student
				
				CW001 cw001 = new CW001();
				EX002 ex002 = new EX002();       //creates instances of each module class
				CE003 ce003 = new CE003();
				
				
				int ID = i+1;                     //increment the ID of the student for each iteration
						
				System.out.println("Enter the student's first name: ");   //get input for student first name
				String name = stdin.next();
				
				System.out.println("Enter the student's last name: ");	   //get input for student last name
				String surname = stdin.next();
				
				studentDetails[i] = new Student(ID,name,surname,cw001,ex002,ce003); // creates a student object and adds it to the array
				
				System.out.println("\nFor Module CW001: ");	  //getting marks for the first module
				
				for (int j=0; j<3; j++) {				//iterate 3 times for each homework mark
					System.out.println("\n\tEnter the student's homework "+(j+1)+" mark: ");        //get input for each homework mark
					double mark = stdin.nextDouble();
					cw001.setHW(j, mark);	       //using the method from CW001 class to set the homework mark	attribute
				}
				
				System.out.println("\n\tEnter the student's final project mark: ");   //getting the project mark
				double project = stdin.nextDouble();
				cw001.setProject(project);          //using the method from CW001 class to set the project mark attribute
				
				System.out.println(" ");
				
				System.out.println("\nFor Module EX002: ");     //getting marks for the second module
				System.out.println("\n\tEnter the student's exam mark: ");    //getting the exam mark
				double exam = stdin.nextDouble();
				ex002.setExam(exam);           //using the method from EX002 class to set the exam mark attribute
				
				System.out.println(" ");
				
				System.out.println("\nFor Module CE003: ");    //getting marks for the third module
				
				for (int k=0; k<4; k++) {				//iterate 4 times for each homework mark
					System.out.println("\n\tEnter the student's homework "+(k+1)+" mark: ");        //get input for each homework mark
					double hwmark = stdin.nextDouble();
					ce003.setHW(k, hwmark);	        //using the method from CE003 class to set each homework mark	
				}
				
				System.out.println("\n\tEnter the student's exam mark: ");   //getting the exam mark
				double finalExam = stdin.nextDouble();
				ce003.setExam(finalExam);      //using the CE003 method to set the exam mark attribute
				
				cw001.calculateFinal();   
				ex002.calculateFinal();       //call the abstract method in each class to calculate the final mark for each
				ce003.calculateFinal();
				
		}
		
		System.out.println(" ");
		
		System.out.println("\nEnter a module name (all in capitals) to print marks for that module or enter anything else to print marks for all modules");
		String choice = stdin.next();    //allows the user to choose a module to see or to choose to see all three

		

		
		//based on which module is chosen, the relevant headings are printed
		//then for every student the printModuleMarks method in the Student class is called and the module name is passed in so it prints the required marks for that module
		if (choice.equals("CW001")) {
			System.out.println("Name"+ "\t" + "Surname  " + "\t" + "HWs" + "\t" + "Project" + "\t" + "Final Mark");
			for (Student x : studentDetails) {
				x.printModuleMarks(choice);
			}
			
		}else if (choice.equals("EX002")) {
			System.out.println("Name"+ "\t" + "Surname  " + "\t" + "Final Mark");
			for (Student x : studentDetails) {
				x.printModuleMarks(choice);
			}
		}
		else if (choice.equals("CE003")) {
			System.out.println("Name"+ "\t" + "Surname  " + "\t" + "CW" + "\t" + "Exam" + "\t" + "Final Mark");
			for (Student x : studentDetails) {
				x.printModuleMarks(choice);
			}
		}
		//if all modules are selected the module names are printed as headings
		//the printAllModuleMarks method from the Student class is called which will print all final marks for all three modules
		else {
			System.out.println("Name"+ "\t" + "  Surname" + "\t" + "CW001" + "\t" + "EX002" + "\t" + "CE003");
			for (Student x : studentDetails) {
				x.printAllModuleMarks();
			}
		}
		

	}

} 
