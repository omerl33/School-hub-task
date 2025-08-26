import java.util.ArrayList;

public class Student extends Person {
    private String name;
    private int id;
    private ArrayList<Course> myCourses = new ArrayList<Course>();

    public Student(int id, String name) {
        super(id, name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<Course> getMyCourses() {
        return myCourses;
    }

    public void setMyCourses(ArrayList<Course> myCourses) {
        this.myCourses = myCourses;
    }
}
