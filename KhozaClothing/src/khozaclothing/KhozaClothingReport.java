
package khozaclothing;


public class KhozaClothingReport {
     private Employee[] employees;

    public KhozaClothingReport (Employee[] employees) {
        this.employees = employees;
    }

    public void printReport() {
        System.out.println("*** Company Employee Salary Report ***");
        for (Employee emp : employees) {
            System.out.println("Name: " + emp.getName() +
                               ", Age: " + emp.getAge() +
                               ", Final Salary: $" + emp.calculateSalary());
        }
    }
}
