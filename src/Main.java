import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int choice = 0;
        System.out.println("Hello");

        StudentManager sm = new StudentManager();
        sm.addStudent("CJ",78);
        sm.addStudent("DD",40);
        sm.addStudent("JJ",44);
        sm.addStudent("Coco",89);

        Scanner sc = new Scanner(System.in);

        while(choice !=8){
            System.out.println("--Menu--");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. List All Students");
            System.out.println("5. Top Student with good grades");
            System.out.println("6. Above Grade");
            System.out.println("7. Average Grade");
            System.out.println("8.Exit");

            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Name :");
                    String name = sc.next();
                    System.out.println("Grade : ");
                    double grade = sc.nextDouble();
                    sm.addStudent(name,grade);
                    break;
                case 2:
                    System.out.println("Name : ");
                    name = sc.next();
                    sm.removeStudent(name);
                    break;

                case 3:
                    System.out.println("Search by name : ");
                    name = sc.next();
                    sm.searchStudent(name);
                    break;

                case 4:
                    System.out.println("List of all Students : ");
                    sm.listAll();
                    break;

                case 5:
                    System.out.println("Top Student of the class : ");
                    sm.topStudent();
                    break;

                case 6:
                    System.out.println("Above grade : ");
                    grade = sc.nextDouble();
                    sm.aboveGrade(grade);
                    break;

                case 7:
                    System.out.println("Average Grade : ");
                    sm.averageGrade();
                    break;

                case 8:
                    System.out.println("-- Exit -- ");
                    break;

                default:
                    System.out.println("Invalid choice ! Please enter 1-8");
                    break;
            }
        }
    }
}
