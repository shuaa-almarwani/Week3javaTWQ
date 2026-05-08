public class PartTime extends Instructor {
    private int hours;

    public PartTime (){}
    public PartTime(String firstName,String lastName,int id, int age , String phoneNumber,char gender,int salary,String department, int houers){
        super(firstName, lastName, id, age, phoneNumber, gender,salary,department);
        this.hours = houers;

    }

    public void setHours(int hours){
        this.hours = hours;
    }
  public int getHours(){
        return hours;
  }
    public void setSalary(int salary) {
        salary = hours * 50;
        super.setSalary(salary);
    }

}
