package labprogram;
import java.util.Scanner;
public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner scanner = new Scanner(System.in);

	        // Gather student information
	        System.out.print("Enter student name: ");
	        String studentName = scanner.nextLine();

	        System.out.print("Enter student ID: ");
	        String studentID = scanner.nextLine();

	        System.out.print("Enter course: ");
	        String course = scanner.nextLine();

	        System.out.print("Enter year of study: ");
	        int yearOfStudy = scanner.nextInt();

	        // Display the Student ID Card
	        System.out.println("\n-------------------------");
	        System.out.println("      Student ID Card");
	        System.out.println("-------------------------");
	        System.out.println("Name: " + studentName);
	        System.out.println("Student ID: " + studentID);
	        System.out.println("Course: " + course);
	        System.out.println("Year of Study: " + yearOfStudy);
	        System.out.println("-------------------------");

	        // Close the scanner
	        scanner.close();

	}

}
