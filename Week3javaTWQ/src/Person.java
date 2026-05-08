public class Person {

    private String firstName;
    private String lastName;
    private int id;
    private int age;
    private String phoneNumber;
    private char gender;


    public Person(String firstName, String lastName, int id, int age, String phoneNumber, char gender) {
this.firstName = firstName;
this.lastName = lastName;
this.id = id;
this.age = age;
this.phoneNumber = phoneNumber;
this.gender = gender;
    }

    public Person() {

    }


    public void setFirstName(String firstName) {
//        if ( (!Character.isDigit(firstName.charAt(0)))) {
//            if (firstName.length() < 3) {
//                this.firstName = firstName;
//                return firstName + "is short name";
//
//            } else {
//                return firstName + " is long name";
//            }
//        }else {
//            return firstName + " start with number ";
//        }
        this.firstName = firstName;

    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setPhoneNumber(String phoneNumber){
        try {
            if (phoneNumber.length()==10 && phoneNumber.startsWith("05")){
                this.phoneNumber = phoneNumber;        }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



    }
    public void setGender(char gender) {
        this.gender = gender;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public int getId (){
        return id;
    }
    public int getAge(){
        return age;
    }
    public String getPhoneNumber(){

        return phoneNumber;
    }
    public char getGender(){
        return gender;
    }

}
