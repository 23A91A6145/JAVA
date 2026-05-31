        // For each loop in objects 
// using for each for objects to iterate properlly



class Student {
    int rollno;
    String name;
    int marks;
}

public class Enhanced_loop2 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.rollno = 1;
        s1.name = "ram";
        s1.marks = 19;

        Student s2 = new Student();
        s2.rollno = 2;
        s2.name = "cherry";
        s2.marks = 22;

        Student s3 = new Student();
        s3.rollno = 3;
        s3.name = "bhanu";
        s3.marks = 34;

        // creating array of students
        Student[] students = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for (Student stud : students) {
            System.out.println(stud.name + " : " + stud.marks);
        }
    }
}
