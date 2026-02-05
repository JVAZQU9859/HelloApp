import java.util.ArrayList;

public class Course {

   private ArrayList<Student> roster; // Collection of Student objects

   public Course() {
      roster = new ArrayList<Student>();
   }
   
   // Return an ArrayList of all Students with a GPA of at least 3.5
   public ArrayList<Student> getDeansList() {
      ArrayList<Student> deansList = new ArrayList<Student>();

      for (Student s : roster) {
         if (s.getGPA() >= 3.5) {
            deansList.add(s);
         }
      }
      return deansList;
   }

   public void addStudent(Student s) {
      roster.add(s);
   }
	
   // main
   public static void main(String[] args) {
      Course course = new Course();
      ArrayList<Student> deanList;
      String first;
      String last;
      double gpa;
      
      first = "Henry";
      last = "Nguyen";
      gpa = 3.5;
      course.addStudent(new Student(first, last, gpa));
      
      first = "Brenda";
      last = "Stern";
      gpa = 2.0;
      course.addStudent(new Student(first, last, gpa));
      
      first = "Lynda";
      last = "Robison";
      gpa = 3.2;
      course.addStudent(new Student(first, last, gpa));
      
      first = "Sonya";
      last = "King";
      gpa = 3.9;
      course.addStudent(new Student(first, last, gpa));

      deanList = course.getDeansList();
      System.out.println("Dean's list:");
      for (Student student : deanList) {
         System.out.println(student);
      }
   }
}