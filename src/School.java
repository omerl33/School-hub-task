import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class School {
    private ArrayList<Course> courses = new ArrayList();
    private ArrayList<Person> people = new ArrayList();

    HashMap<Integer, List<Course>> sysHour = new HashMap();

    public void printAllWorkerInSchool() {
        for (Person person : people) {
            if (person instanceof Worker) {
                System.out.println("My name is: " + person.getName());
                System.out.println("My role in school is: ");
                ((Worker) person).sayRole();
            }
        }
    }

    public void addCourseToSchool(Course course) {
        courses.add(course);
    }

    public void removeCourseFromSchool(Course course) {
        courses.remove(course);
    }

    public void addPersonToSchool(Person person) {
        people.add(person);
    }

    public void addLessonToSys(Course course, Integer hour) {
        if (sysHour.containsKey(hour)) {
            sysHour.get(hour).add(course);
        } else {
            ArrayList<Course> courses = new ArrayList<>();
            courses.add(course);
            sysHour.put(hour, courses);
        }

    }
    public void printAllDayCourses(){
        ArrayList<Course> courses1;
        for (Integer hour : sysHour.keySet()){
            courses1 = (ArrayList<Course>) sysHour.get(hour);
            System.out.println("The time is: " + hour);
            System.out.println("The courses in this hour are: " );
            for (Course course : courses1){
                System.out.println(course.getNameOfTheCourse());
            }
        }

    }
}
