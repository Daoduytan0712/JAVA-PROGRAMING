package Cau18;
import java.util.ArrayList;

class Course {
    private String name;
    private ArrayList<String> students;

    public Course(String name) {
        this.name = name;
        this.students = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addStudent(String student) {
        students.add(student);
    }

    public ArrayList<String> getStudents() {
        return students;
    }

    public int getNumberOfStudents() {
        return students.size();
    }
}

public class CourseTest {
    public static void main(String[] args) {
        Course course1 = new Course("Lap trinh Java");
        Course course2 = new Course("HQT_CSDL");

        course1.addStudent("QuanggCK");
        course1.addStudent("Phan Si Thanh");
        course1.addStudent("Nguyễn Phúc Tâm Huy");

        course2.addStudent("Nguyễn Hữu Trọng");
        course2.addStudent("Nguyễn Huỳnh Tường");
        course2.addStudent("Nguyễn Tấn Đạt");
        System.out.println("Khóa học: " + course1.getName());
        System.out.println("Số sinh viên: " + course1.getNumberOfStudents());
        System.out.println("Danh sách sinh viên: " + course1.getStudents());

        System.out.println();

        System.out.println("Khóa học: " + course2.getName());
        System.out.println("Số sinh viên: " + course2.getNumberOfStudents());
        System.out.println("Danh sách sinh viên: " + course2.getStudents());
    }
}
