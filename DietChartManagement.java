package Package;

import java.util.Scanner;

public class DietChartManagement {
	 public static void main(String[] args) {
	     Scanner sc = new Scanner(System.in);

	     System.out.print("Enter Patient Name: ");
	     String name = sc.nextLine();

	     System.out.print("Enter Health Condition: ");
	     String condition = sc.nextLine();

	     System.out.print("Enter Breakfast: ");
	     String breakfast = sc.nextLine();

	     System.out.print("Enter Lunch: ");
	     String lunch = sc.nextLine();

	     System.out.print("Enter Dinner: ");
	     String dinner = sc.nextLine();

	     PatientDiet patient = new PatientDiet(name, condition, breakfast, lunch, dinner);

	     patient.displayDiet();

	     System.out.println("\nUpdate Diet:");
	     System.out.print("Enter new Breakfast: ");
	     breakfast = sc.nextLine();

	     System.out.print("Enter new Lunch: ");
	     lunch = sc.nextLine();

	     System.out.print("Enter new Dinner: ");
	     dinner = sc.nextLine();

	     patient.updateDiet(breakfast, lunch, dinner);

	     patient.displayDiet();

	     sc.close();
	 }
	}