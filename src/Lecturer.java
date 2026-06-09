public class Lecturer extends Staff {
    private int teachingHours;

    public Lecturer(int id, String name, double baseSalary, int teachingHours) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        this.teachingHours = teachingHours;
    }

    @Override
    public double calculateTotalSalary() {
        return  baseSalary + (teachingHours * 200.000);
    }

    public int getTeachingHours() {
        return teachingHours;
    }

    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }

}
