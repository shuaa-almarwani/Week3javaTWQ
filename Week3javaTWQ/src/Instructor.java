public class Instructor extends Person {

    private int salary;
    private String department;


    public Instructor() {

    }
    public Instructor(String firstName, String lastName, int id, int age, String phoneNumber, char gender, int salary, String department) {
        super(firstName, lastName, id, age, phoneNumber, gender);
        this.salary = salary;
        this.department = department;
    }
    public void setSalary(int salary) {
    this.salary = salary;
    }
    public void setDepartment(String department) {
this.department = department;
    }
    public int getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }
}
