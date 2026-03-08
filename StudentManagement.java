import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class Student {
    String name;
    double gpa;

    public Student(String Pname, double Pgpa){
        this.name = Pname;
        this.gpa = Pgpa;
    }

    public String toString() {
        return name + " (GPA: " + gpa + ")";
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Aashir", 3.5));
        students.add(new Student("Hammad", 3.7));
        students.add(new Student("Awaab", 3.2));
        students.add(new Student("Ali", 1.9));
        students.add(new Student("Ahmed", 3.1));

        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().gpa < 2.0) {
                it.remove();
            }
        }

        Student topper = students.get(0);
        for (Student s : students) {
            if (s.gpa > topper.gpa) {
                topper = s;
            }
        }

        int deansListcount = 0;
        for (Student s : students) {
            if (s.gpa > 3.5) {
                deansListcount++;
            }
        }

        System.out.println("Topper: " + topper.name + " with GPA " + topper.gpa);
        System.out.println("Number of students on Dean's List: " + deansListcount);
    }
}