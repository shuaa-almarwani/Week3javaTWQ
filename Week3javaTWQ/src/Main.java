//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
//    Student student1 = new Student();
//    student1.firstName = "shuaa";
//    student1.lastName = "almarwani";
//    student1.id = 1;
//    student1.age = 19;
//    student1.phoneNumber = "0546889463";
//    student1.gender = 'F';


    Student student1 = new Student("shuaa", "almarwani", 1, 26, "0546889463", 'F', 5.00);
    //-------------------------------------------
    Student student2 = new Student("Ahmed", "Ali", 2, 27, "0528364920", 'M', 4.50);
    //--------------------------------------------
    Student student3 = new Student("Ali", "Kahled", 3, 22, "0573927409", 'M', 4.55);
    //--------------------------------------------
    Student student4 = new Student("SARA", "ali", 4, 22, "0574092346", 'F', 3.90);

    //-------------------------------------------

//    Student student5 = new Student( "Norah", "Ahmed", 5, 20, "0549302748", 'F');
    // --------------------------------------------------
    Student student6 = new Student();
    student6.setFirstName("Shuaa");
    student6.setLastName("ahmed");
    student6.setId(6);
    student6.setAge(23);
    student6.setPhoneNumber("439274");
    student6.setGender('M');


//    System.out.println(student6.printFirstAndLastName("shuaa","almarwani"));

//    System.out.println(student6.printAllInfo("ali","ahmid",33,22,"0564739274",'M'));
    Instructor instructor1 = new Instructor("SARA", "ali", 4, 22, "0574092346", 'F', 10000, "it");
    Instructor instructor2 = new Instructor("ali", "ahmed", 7, 32, "0514034346", 'M', 15000, "Marketing");
    Instructor instructor3 = new Instructor();
    instructor3.setFirstName("shuaa");
    instructor3.setLastName("almarwani");
    instructor3.setId(33);
    instructor3.setAge(26);
    instructor3.setPhoneNumber("0546779483");
    instructor3.setGender('F');
    instructor3.setSalary(25000);
    instructor3.setDepartment("IT");

    FullTime fullTime = new FullTime();
    fullTime.setFirstName("Norah");
    fullTime.setLastName("Ali");
    fullTime.setDepartment("IT");
    fullTime.setBonus(1500);
fullTime.setSalary(5000);
PartTime partTime = new PartTime();
    partTime.setFirstName("Ahmed");
    partTime.setLastName("Fahad");
    partTime.setDepartment("HR");
    partTime.setHours(5);


    System.out.println("Full Time Employee: "
            + fullTime.getFirstName() + " " + fullTime.getLastName()
            + " || Department: " + fullTime.getDepartment()
            + " || Bonus: " + fullTime.getBonus()
    + "|| Salary: "+ fullTime.getSalary());

    System.out.println("Part Time Employee: "
            + partTime.getFirstName() + " " + partTime.getLastName()
            + " || Department: " + partTime.getDepartment()
            + " || Hours: " + partTime.getHours()
    + "|| Salary: " + partTime.getSalary());

}


