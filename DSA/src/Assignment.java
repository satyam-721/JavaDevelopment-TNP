import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

class Student{
    int roll;
    int marks;
    String name;

    public Student(int roll, int marks, String name) {
        this.roll = roll;
        this.marks = marks;
        this.name = name;
    }

    public static void Display(){
        System.out.println("1) Marks");
    }

    @Override
    public String toString() {
        return "{" +
                "roll=" + roll +
                ", marks=" + marks +
                ", name='" + name + '\'' +
                '}';
    }

}

public class Assignment {
    public static void main(String[] args){
    //    Student st=new Student(roll,marks,name);

        ArrayList<Student> students = new ArrayList<>();
        while (true) {
            System.out.println("1) Add a record");
            System.out.println("2) Read a record");
            System.out.println("3) Read All Records");
            System.out.println("4) Get Marks Dynamically");
            System.out.println("Enter your choice");
            Scanner sc=new Scanner(System.in);
            int c = sc.nextInt();
            if (c==1){
                System.out.print("Enter name");
                sc.nextLine();
                String name=sc.nextLine();

                System.out.println("Enter roll");
                int roll=sc.nextInt();
                System.out.println("Enter marks");
                int marks=sc.nextInt();
                students.add(new Student(roll,marks,name));
            }
            else if(c==2){
                System.out.println("Enter the rollno To be searched");
                int check=sc.nextInt();
                for (Student i:students){

                    if (i.roll==check){
                        System.out.println(i);
                        break;
                    }

                }
            }
            else if(c==3){
                for(Student i:students){
                    System.out.println(i);
                }
            }
            else if(c==4){

            }
        }

    }
}
