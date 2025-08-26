import java.util.ArrayList;

public class Teacher extends Worker {

    private int id;
    private ArrayList<Course> courseTeaching = new ArrayList<Course>();

    public Teacher(int id, String name) {
        super(id, name);
    }


    @Override
    public void sayRole() {
        System.out.println("Teacher");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<Course> getCourseTeaching() {
        return courseTeaching;
    }

    public void setCourseTeaching(ArrayList<Course> courseTeaching) {
        this.courseTeaching = courseTeaching;
    }

    public void addCourse(Course course) {
        courseTeaching.add(course);
    }

    public void removeCourse(Course course) {
        courseTeaching.remove(course);
    }

    public void printAllCourseTeaching() {
        System.out.println("The courses that " + getName() + " teaching are: ");
        for (Course course : courseTeaching) {
            System.out.println(course.getNameOfTheCourse());
        }
    }
}
