
package khozaclothing;


public class KhozaClothing {

    
    public static void main(String[] args) {
       
        Employer employer = new Employer("Tebza", 26, 26000, 4500);
        Workers workers = new Workers("Bafo", 23, 3000, new int[]{2000, 2500, 3000});
        Workers Workers1 = new Workers("Lucas", 21, 40000, new int[]{1500, 1800, 2000});

        Employee[] employees = {employer, workers, Workers1};
        KhozaClothingReport report = new KhozaClothingReport(employees);

        report.printReport();
    }
    }
    

