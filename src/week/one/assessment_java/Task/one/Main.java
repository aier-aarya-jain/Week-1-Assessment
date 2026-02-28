/**
 * 
 */
package week.one.assessment_java.Task.one;
import java.util.ArrayList;
import  java.util.List;
/**
 * 
 */
public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Trainee> traineeList = new ArrayList<>();

     
        traineeList.add(new TechnicalTrainee("T01", "Amit", 12));
        traineeList.add(new SoftSkillTrainee("T02", "Neha", 15));
        traineeList.add(new TechnicalTrainee("T03", "Rohit", 9));
        traineeList.add(new SoftSkillTrainee("T04", "Sneha", 20));

        TrainingReport report = new TrainingReport(traineeList);
        report.generateReport();

	}

}
