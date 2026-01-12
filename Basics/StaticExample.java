
class School {
    static String SchoolName = "Ideal Co-Ed Academy";
    private String Student;
    private int classNum;
    private int rollNum;

    public School(String Student, int classNum, int rollNum) {
        this.Student = Student;
        this.classNum = classNum;
        this.rollNum = rollNum;
    }

    public void setData(String student, int classNum, int rollNum) {
        this.Student = student;
        this.classNum = classNum;
        this.rollNum = rollNum;
    }

    public void getData() {
        System.out.println("School Name: " + SchoolName);
        System.out.println("Student Name: " + Student);
        System.out.println("Class : " + classNum);
        System.out.println("Roll number: " + rollNum);
    }

    public static School setStudentData(String student, int classNum, int rollNum) {
        return new School(student, classNum, rollNum);
    }

}

public class StaticExample {

    public static void main(String[] args) {

        School obj1 = School.setStudentData("nimesh", 8, 33);
        obj1.getData();
    }

}
