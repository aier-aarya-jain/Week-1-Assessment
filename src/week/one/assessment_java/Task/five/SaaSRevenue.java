/**
 * 
 */
package week.one.assessment_java.Task.five;

/**
 * 
 */
public class SaaSRevenue {
	
	    public double calculateRevenue(String tier) {
	        return getBaseRevenue(tier);
	    }


	    public double calculateRevenue(String tier, String[] addons) {
	        double revenue = getBaseRevenue(tier);
	        revenue += getAddonsRevenue(addons);
	        return revenue;
	    }

	    
	    public double calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

	        double base = getBaseRevenue(tier);
	        double addonsRevenue = getAddonsRevenue(addons);

	        System.out.println("Base = " + base);
	        System.out.print("Addons = ");


	        for (int i = 0; i < addons.length; i++) {
	            double value = getSingleAddonValue(addons[i]);
	            System.out.print((int)value);
	            if (i < addons.length - 1) {
	                System.out.print(" + ");
	            }
	        }

	        System.out.println(" = " + addonsRevenue);

	        double subtotal = base + addonsRevenue;
	        System.out.println("Subtotal = " + subtotal);

	        double discount = 0;
	        if (yearly) {
	            discount = subtotal * 0.15;
	            System.out.println("Yearly discount = " + discount);
	            subtotal -= discount;
	        }

	        System.out.println("After discount = " + subtotal);

	        double referralBonus = referrals * 500;
	        System.out.println("Referrals = +" + referralBonus);

	        double finalRevenue = subtotal + referralBonus;
	        System.out.println("Final Revenue = " + finalRevenue);

	        return finalRevenue;
	    }
	    private double getBaseRevenue(String tier) {
	        switch (tier) {
	            case "BASIC": return 3000;
	            case "PRO": return 8000;
	            case "ENTERPRISE": return 20000;
	            default: return 0;
	        }
	    }


	    private double getAddonsRevenue(String[] addons) {
	        double total = 0;
	        for (String addon : addons) {
	            total += getSingleAddonValue(addon);
	        }
	        return total;
	    }


	    private double getSingleAddonValue(String addon) {
	        switch (addon) {
	            case "STORAGE": return 2000;
	            case "SUPPORT": return 5000;
	            case "AI-MODULE": return 12000;
	            default: return 0;
	        }
	    }

}
