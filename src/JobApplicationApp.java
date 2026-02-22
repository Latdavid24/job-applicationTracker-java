import model.Application;
import service.EvaluateApplication;

public class JobApplicationApp {
    public static void main(String[] args) {

        String[] companies = {"Google", "Amazon", "Microsoft", "Meta", "Apple"};

        for (String company : companies) {
            Application app = new Application(company, "Software Engineer", 3, true);

            String status = EvaluateApplication.evaluate(app);

            System.out.println("Company: " + app.company);
            System.out.println("Role: " + app.jobTitle);
            System.out.println("Status: " + status);
            System.out.println("-------------------");
        }
    }
}