
package khozaclothing;


public class Workers extends Employee {
    private int[] monthlySales;

public Workers(String name,int age,double Normalsalary, int[] monthlySales){
    super(name,age,Normalsalary);
    this.monthlySales = monthlySales;
}

    public int[] getMonthlySales() {
        return monthlySales;
    }

   public double calculateCommission() {
        int totalSales = 0;
        for (int sale : monthlySales) {
            totalSales += sale;
        }
        return totalSales * 0.05; // 5% commission
    }

    @Override
    public double calculateSalary() {
        return getNormalsalary() + calculateCommission();
    } 
}
