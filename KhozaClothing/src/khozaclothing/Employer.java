
package khozaclothing;


public class Employer extends Employee  {
    private double overTimeSalary;
     // constractor
    public Employer(String name, int age,double Normalsalary,double overTimeSalary){
         super( name, age, Normalsalary);
         this.overTimeSalary = overTimeSalary;
     }

    @Override
    public double calculateSalary() {
       return getNormalsalary()+ overTimeSalary;
    }

}
