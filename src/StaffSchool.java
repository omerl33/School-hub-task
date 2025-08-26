public class StaffSchool extends Worker {
    private int hoursWork;

    public StaffSchool(int id, String name) {
        super(id, name);
    }

    public int getHoursWork() {
        return hoursWork;
    }

    public void setHoursWork(int hoursWork) {
        this.hoursWork = hoursWork;
    }

    @Override
    public void sayRole() {
        System.out.println( "Staff School");
    }
}
