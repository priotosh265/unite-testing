import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class LoanEligibilityServiceTest {

    LoanEligibilityService service = new LoanEligibilityService();

    // 1. Happy path
    @Test
    public void shouldApproveEligibleApplicant() {
        assertTrue(service.isEligible(50000, 750, 1));
    }

    // 2. Minimum income boundary
    @Test
    public void shouldApproveApplicantWithMinimumIncome() {
        assertTrue(service.isEligible(25000, 700, 1));
    }

    // 3. Income below threshold
    @Test
    public void shouldRejectApplicantBelowMinimumIncome() {
        assertFalse(service.isEligible(24999, 700, 1));
    }

    // 4. Minimum credit score boundary
    @Test
    public void shouldApproveApplicantWithMinimumCreditScore() {
        assertTrue(service.isEligible(30000, 650, 1));
    }

    // 5. Credit score below threshold
    @Test
    public void shouldRejectApplicantBelowMinimumCreditScore() {
        assertFalse(service.isEligible(30000, 649, 1));
    }

    // 6. Maximum allowed existing loans
    @Test
    public void shouldApproveApplicantWithTwoExistingLoans() {
        assertTrue(service.isEligible(30000, 700, 2));
    }

    // 7. Too many existing loans
    @Test
    public void shouldRejectApplicantWithThreeExistingLoans() {
        assertFalse(service.isEligible(30000, 700, 3));
    }

    // 8. Negative income
    @Test
    public void shouldRejectNegativeIncome() {
        assertFalse(service.isEligible(-1000, 700, 1));
    }

    // 9. Negative credit score
    @Test
    public void shouldRejectNegativeCreditScore() {
        assertFalse(service.isEligible(30000, -10, 1));
    }

    // 10. Negative existing loans
    //BUG
    @Test
    public void shouldRejectNegativeExistingLoans() {
        assertFalse(service.isEligible(30000, 700, -1));
    }

    // 11. Multiple conditions failing
    @Test
    public void shouldRejectApplicantWhenMultipleConditionsFail() {
        assertFalse(service.isEligible(20000, 600, 4));
    }

    // 12. Zero income
    @Test
    public void shouldRejectZeroIncome() {
        assertFalse(service.isEligible(0, 700, 1));
    }

    // 13. Zero existing loans
    @Test
    public void shouldApproveApplicantWithZeroExistingLoans() {
        assertTrue(service.isEligible(30000, 700, 0));
    }
}