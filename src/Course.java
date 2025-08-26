import java.util.ArrayList;

public class Course {
    private String nameOfTheCourse;
    private ArrayList<Student> students = new ArrayList<Student>();
    private Teacher teacher;

    public Course(String nameOfTheCourse) {
        this.nameOfTheCourse = nameOfTheCourse;
    }

    public String getNameOfTheCourse() {
        return nameOfTheCourse;
    }

    public void setNameOfTheCourse(String nameOfTheCourse) {
        this.nameOfTheCourse = nameOfTheCourse;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
        teacher.addCourse(this);
    }

    public void joinToTheCourse(Student student) {
        students.add(student);
    }

    public void leaveTheCourse(Student student) {
        students.remove(student);
    }


    public void printCoursePage() {
        System.out.println("The name of the course is: " + nameOfTheCourse);
        System.out.println("The teacher that teach in the course is: " + teacher.getName());
        System.out.println("The students in the course are: ");
        for (Student student : students) {
            System.out.println(student.getName());
        }
    }
}
