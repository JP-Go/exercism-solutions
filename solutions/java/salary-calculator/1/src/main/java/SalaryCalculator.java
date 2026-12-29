public class SalaryCalculator {

    private final double BASE_SALARY = 1000.0;
    
    public double salaryMultiplier(int daysSkipped) {
        return daysSkipped >= 5 ? 0.85: 1.0;
    }

    public int bonusMultiplier(int productsSold) {
        return productsSold >= 20 ? 13 : 10;
    }

    public double bonusForProductsSold(int productsSold) {
        return productsSold * bonusMultiplier(productsSold);
    }

    public double finalSalary(int daysSkipped, int productsSold) {
        double calculatedSalary = BASE_SALARY * salaryMultiplier(daysSkipped) + bonusForProductsSold(productsSold);
        return calculatedSalary > 2000.0 ? 2000 : calculatedSalary ;
    } 
}
