/**
 * 
 */
package week.one.assessment_java.Task.two;

/**
 * 
 */
public class Employee extends Person {
	private int id;

    public Employee(String name, int id) {
        super(name);   // Calls Person constructor first
        this.id = id;
        System.out.println("Employee created");
    }

    public int getId() {
        return id;
    }
}
