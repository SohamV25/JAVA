package Basics;

class Student{
    String name, course;
    int PRN;
    int marks[] = new int[3];

    public void displayDetails(){
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Prn: " + PRN);
        System.out.println("Total Marks: " + totalMarks());
        System.out.println("Average Marks: " + averageMarks());
    }

    public int totalMarks(){
        int sum = 0;
        for(int i : marks){
            sum = sum + i;
        }
        return sum;
    }

    public int averageMarks(){
        return totalMarks() / marks.length;
    }
}

public class StudentTest{
    public static void main(String[] args) {
        int marks[]={50,60,70};
        Student std = new Student();

        std.PRN = 3124;
        std.name = "Soham";
        std.course = "CSE";
        std.marks = marks;

        std.displayDetails();
    }
}