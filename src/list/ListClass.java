package list;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Student {
    private String name;
    private double gpa;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}

public class ListClass {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ujwal", 8.6));
        students.add(new Student("Kiran", 9.6));
        students.add(new Student("Gaurav", 8.9));
        students.add(new Student("Pranav", 8.9));

        Comparator<Student> comparator = Comparator.comparing(Student::getGpa).thenComparing(Student::getName).reversed();

//        students.sort((a, b) -> {
//            if (b.getGpa() - a.getGpa() > 0)
//                return 1;
//            else if (b.getGpa() - a.getGpa() < 0)
//                return -1;
//            else
//                return 0;
//        });
        students.sort(comparator);

        for (Student student: students)
            System.out.println(student.toString());

    }
}
