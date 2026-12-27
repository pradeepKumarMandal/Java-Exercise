class Employee{
    int id;
    int salary;
    String name;
    public void printDetails(){
        System.out.println("My id is " + id);
        System.out.println("and my name is "+ name);
    }

    public int getSalary(){
        return salary;
    }
}

public class File12_oopsBasics {
    public static void main(String[] args){
        Employee emp1 = new Employee() ;   // Instantiating a new Employee Object
        Employee emp2 = new Employee() ;   // Instantiating a new Employee Object

        // setting attributes
        emp1.name = "pradeep kumar mandal" ;
        emp1.id = 301 ;
        emp1.salary = 150000 ;

        emp2.name = "Harry" ;
        emp2.id = 363 ;
        emp2.salary = 120000 ;

        // Printing the Attributes
        emp1.printDetails();
        emp2.printDetails();
        int salary = emp2.getSalary();
        System.out.println(salary);
        // System.out.println(emp1.id);
        // System.out.println(emp2.name);


    }
}
