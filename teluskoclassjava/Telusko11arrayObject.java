package teluskoclassjava;

class Student {
    int rollno;
    String name;
    int marks;
}

public class Telusko11arrayObject {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.rollno = 1;
        s1.name = "Soumili";
        s1.marks = 88;

        Student s2 = new Student();
        s2.rollno = 2;
        s2.name = "Omika";
        s2.marks = 67;

        Student s3 = new Student();
        s3.rollno = 3;
        s3.name = "ambika";
        s3.marks = 97;

        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for (Student stud : students) {
            System.out.println(stud.name + " : " + stud.marks);
        }

        // for (int i = 0; i < students.length; i++) {
        // System.out.println(students[i].name + " : " + students[i].marks + " : " +
        // students[i].rollno);
        // }

        // int nums[] = new int[6];
        // nums[0] = 4;
        // nums[1] = 8;
        // nums[2] = 9;
        // nums[3] = 3;

        // for (int i = 0; i < nums.length; i++) {
        // System.out.println(nums[i]);
        // }

    }
}
