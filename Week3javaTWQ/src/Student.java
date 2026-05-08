public class Student extends Person{


private double GPA;

    public Student(String firstName, String lastName, int id, int age, String phoneNumber, char gender, double GPA) {
        super(firstName,lastName,id,age,phoneNumber,gender);
        this.GPA = GPA;
    }

    public Student() {

    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }
    public double getGPA() {
        return GPA;
    }


    public String printFirstAndLastName (String firstName, String lastName){
        return firstName +" "+lastName;
    }
//    public Object printAllInfo( String firstName, String lastName, int id, int age, String phoneNumber, char gender){
//        return firstName+ " "+lastName+" "+id+" "+age+" "+phoneNumber+" "+gender;
//
//    }
    public String printAllInfo( String firstName, String lastName, int id, int age, String phoneNumber, char gender){
        return firstName+ " "+lastName+" "+id+" "+age+" "+phoneNumber+" "+gender;

    }

}
