
import java.util.ArrayList;
import java.util.stream.*;
public class StudentManager {

    ArrayList<Student> students = new ArrayList<Student>();

    public void addStudent(String name,double grade){
        students.add(new Student(name,grade));
    }

    public void removeStudent(String name){

        students.removeIf(student-> student.getName().equalsIgnoreCase(name));
    }

    public void searchStudent(String name){
        students.stream().filter(student-> student.getName().equalsIgnoreCase(name)).forEach(System.out::println);
    }

    public void listAll(){
        students.forEach(students-> System.out.println(students));
    }

    public void topStudent(){
        students.stream().max((s1,s2)-> Double.compare(s1.getGrade(),s2.getGrade()))
                .ifPresent(System.out::println);

    }


    public void aboveGrade(double grade){
        students.stream().filter(student-> student.getGrade()>grade).forEach(System.out::println);
    }
    public void averageGrade(){
        double avg = students.stream().mapToDouble(Student::getGrade).average().getAsDouble();
        System.out.println("Average : "+ avg);

    }

}
