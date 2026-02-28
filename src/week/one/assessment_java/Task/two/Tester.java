/**
 * 
 */
package week.one.assessment_java.Task.two;

/**
 * 
 */
public class Tester extends Employee{
	public Tester(String name, int id) {
        super(name, id);
    }

    public void work() {
        System.out.println(getName() + " (ID " + getId() + ") is testing software");
    }
}
