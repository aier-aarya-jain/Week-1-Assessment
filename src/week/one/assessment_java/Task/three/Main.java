/**
 * 
 */
package week.one.assessment_java.Task.three;

/**
 * 
 */
public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MobilePhone phone = new MobilePhone(50);

        phone.charge(30);
        phone.useBattery(20);

        phone.displayBatteryLevel();
	}

}
