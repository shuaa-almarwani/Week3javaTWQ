public class FullTime extends Instructor {
    private int bonus;

    public FullTime (){}
    public FullTime(String firstName,String lastName,int id, int age , String phoneNumber,char gender,int salary,String department, int bonus){
        super(firstName, lastName, id, age, phoneNumber, gender,salary,department);
        this.bonus = bonus;

    }
public void setBonus(int bonus){
        this.bonus = bonus;
}
   public int getBonus(){
        return bonus;
   }
    public void setSalary(int salary) {
        super.setSalary(salary + bonus);
    }
}
