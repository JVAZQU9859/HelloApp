public class Student {

   private String firstName;
   private String lastName;
   private double gpa;

   public Student(String firstName, String lastName, double gpa) {
      this.firstName = firstName;
      this.lastName = lastName;
      this.gpa = gpa;
   }

   public double getGPA() {
      return gpa;
   }

   @Override
   public String toString() {
      return firstName + " " + lastName + " (GPA: " + gpa + ")";
   }
}
