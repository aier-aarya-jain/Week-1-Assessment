/**
 * 
 */
package week.one.assessment_java.Task.four;

/**
 * 
 */
public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Machine m1 = new Machine(201, "CNC");
        Machine m2 = new Machine(202, "Robotic Arm");

        m1.displayDetails();
        m2.displayDetails();

        System.out.println("Total Machines: " + Machine.getMachineCount());
	}

}
