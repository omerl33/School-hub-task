public class Demo {
    public static void main(String[] args) {
        School school = new School();
        Course math = new Course("Math");
        Course english = new Course("English");

        Student omer = new Student(1, "Omer");
        Student gal = new Student(2, "gal");

        Teacher adi = new Teacher(3, "Adi");

        school.addCourseToSchool(math);
        school.addCourseToSchool(english);

        school.addPersonToSchool(omer );
        school.addPersonToSchool(gal );
        school.addPersonToSchool(adi);

        math.setTeacher(adi);
        math.joinToTheCourse(omer);
        math.joinToTheCourse(gal);

        school.printAllWorkerInSchool();

        school.addLessonToSys(math , 8);
        school.addLessonToSys(math , 9);
        school.addLessonToSys(english , 8);

        school.printAllDayCourses();
    }
}
