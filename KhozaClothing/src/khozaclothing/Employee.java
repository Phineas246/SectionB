
package khozaclothing;


public class Employee extends Person {
    private double Normalsalary;
    
    // constractor
    public Employee(String name,int age,double Normalsalary){
        super(name, age);
        this.Normalsalary = Normalsalary;
    }
    //getter for salary
    public double getNormalsalary() {
        return Normalsalary;
    }
    
     public double calculateSalary() {
        return Normalsalary ; 
    }
    
    
}
