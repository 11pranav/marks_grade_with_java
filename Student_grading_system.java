package assignment_12;
import java.util.Scanner;
public class Student_grading_system {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int marks[] = new int[6];
		int total = 0;
		double average;
		String Grade;
		System.out.println("Enter Marks of 5 subjects:- ");
		for (int i=1;i<6;i++) {
			System.out.println("Subject "+(i)+":- ");
			marks[i]= sc.nextInt();
			total += marks[i];	
		}
		average = total/5.0;
		if(average >=75) {
			Grade = "Distinction";
		}
		else if(average >= 60) {
			Grade = "First Class";
		}
		else if(average >=55) {
			Grade = "Second Class";
		}
		else if(average<35) {
			Grade = "Pass";
		}
		else
			Grade = "Fail";
System.out.println("Total Marks = "+total);
System.out.println("Average = "+average);
System.out.println("Grade = "+Grade);
	}
}

//		Scanner sc = new Scanner(System.in);
//		int marks[] = new int[5];
//		int total = 0;
//		double average;
//		String grade;
//	    System.out.println("Enter marks of 5 subjects: ");
//	    for (int i =1;i<=4;i++) {
//	    	System.out.println("Subject " + (i)+":- ");
//	    	marks[i] = sc.nextInt();
//	    	total += marks[i];
//	    }
//	    average = total/5.0;
//	    if (average>=75) {
//	    	grade = "Distinction";
//	    	}
//	    else if (average >= 60) {
//	    	grade = "First class";
//	    	}
//	    else if(average >=55) {
//	    	grade = "Second class";
//	    	}
//	    else if(average <35) {
//	    	grade = "Pass";
//	    	}
//	    else
//	    	grade = "Fail";
//	    System.out.println("Total Marks = "+ total );
//	    System.out.println("Average = " + average);
//	    System.out.println("Grade = " + grade);
////	    sc.close();
//	    }
//	}
	




