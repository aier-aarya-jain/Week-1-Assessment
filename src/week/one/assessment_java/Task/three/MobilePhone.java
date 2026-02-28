/**
 * 
 */
package week.one.assessment_java.Task.three;

/**
 * 
 */
public class MobilePhone {
	 private int batteryLevel;


	    public MobilePhone(int initialBattery) {
	        this.batteryLevel = initialBattery;
	    }
	    public void charge(int amount) {
	        batteryLevel += amount;
	        if (batteryLevel > 100) {
	            batteryLevel = 100;
	        }
	    }


	    public void useBattery(int amount) {
	        batteryLevel -= amount;
	        if (batteryLevel < 0) {
	            batteryLevel = 0;
	        }
	    }
	    public void displayBatteryLevel() {
	        System.out.println("Battery Level: " + batteryLevel + "%");
	    }
}
