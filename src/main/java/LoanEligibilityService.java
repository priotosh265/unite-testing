public class LoanEligibilityService {

    public boolean isEligible(int monthlyIncome, int creditScore, int existingLoans) {

        if (monthlyIncome >= 25000 && creditScore >= 650 && existingLoans < 3) {
            return true;
        }

        return false;
    }
}