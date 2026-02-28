/**
 * 
 */
package week.one.assessment_java.Task.five;

/**
 * 
 */
public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SaaSRevenue revenueCalculator = new SaaSRevenue();

        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        revenueCalculator.calculateRevenue(tier, addons, yearly, referrals);

	}

}
