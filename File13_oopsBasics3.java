// Access Modifiers  -> private , public , protected , default

class Employee{
    private String name ;
    private int age ;
    private float salary ;

    // Setter
    public void setName(String n){
        name = n ;
    }
    public void setAge(int a){
        age = a;
    }
    public void setSalary(float s){
        salary = s;
    }

    // Getter
    public String getName(){
        return name ;
    }
    public int getAge(){
        return age ;
    }
    public float getSalary(){
        return salary ;
    }
}

public class File13_oopsBasics3 {
    public static void main(String[] args){
        Employee emp1 = new Employee() ;
        emp1.setName("Rohit") ;
        emp1.setAge(29) ;
        emp1.setSalary(89000) ;

        System.out.println(emp1.getName()) ;
        System.out.println(emp1.getAge()) ;
        System.out.println(emp1.getSalary()) ;

    }
}
