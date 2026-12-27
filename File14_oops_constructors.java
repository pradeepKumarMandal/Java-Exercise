// Constructors

class Employee{
    private String name ;
    private int age ;
    private float salary ;

    public Employee(){

    }

    public Employee(String s , int i , float f){
        name = s ;
        age = i ;
        salary = f ;
    }

    public Employee(String s , int i){
        name = s;
        age = i ;
    }

    public Employee(float f){
        salary = f ;
    }

    public void getDetails(){
        System.out.println("Name : "+ name) ;
        System.out.println("Salary : "+salary) ;
        System.out.println("Age : "+age) ;
    }


}

public class File14_oops_constructors{
    public static void main(String[] args){
        Employee emp1 = new Employee() ;
        Employee emp2 = new Employee("Rohit" , 26 , 88000) ;
        Employee emp3 = new Employee("Rahul" , 32) ;

        emp1.getDetails();
        emp2.getDetails();
        emp3.getDetails();
    }
}