package Package;

class PatientDiet {
 String name;
 String condition;
 String breakfast;
 String lunch;
 String dinner;

 PatientDiet(String name, String condition, String breakfast, String lunch, String dinner) {
     this.name = name;
     this.condition = condition;
     this.breakfast = breakfast;
     this.lunch = lunch;
     this.dinner = dinner;
 }


 void updateDiet(String breakfast, String lunch, String dinner) {
     this.breakfast = breakfast;
     this.lunch = lunch;
     this.dinner = dinner;
     System.out.println("Diet updated successfully!");
 }


 void displayDiet() {
     System.out.println("\n--- Diet Chart ---");
     System.out.println("Patient Name: " + name);
     System.out.println("Health Condition: " + condition);
     System.out.println("Breakfast: " + breakfast);
     System.out.println("Lunch: " + lunch);
     System.out.println("Dinner: " + dinner);
 }
}


