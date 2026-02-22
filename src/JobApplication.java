
public class JobApplication {
    public static void main(String[] args) {
        String jobTitle = "Software Engineer";
        int yearsExperience = 3;
        boolean hasResume = true;
        // Comapny list
        String[] companies = {"Google", "Amazon", "Meta", "Microsoft", "Apple"};
        //loop through companies
        for (int i = 1; i <= 100; i++) {
            String company = companies[(i - 1) % companies.length]; //filters through companies
            int applicationNumber = i + 1;

            System.out.println("Checking Application #" + applicationNumber);
            System.out.println("Company: " + company);
            System.out.println("Role: " + jobTitle);

            // return the application status
            String status = evaluateCandidate(yearsExperience, hasResume);
            System.out.println("Status: " + status);
        }
    }


    // Methods [ not inside main]

    public static String evaluateCandidate(int yearsExperience, boolean hasResume) {
        // hard stop system will reject immediately if no resume is presented
        if (!hasResume) {
            return "Application Rejected: Missing Resume";
        }
        // expierence based on
        if (yearsExperience >= 3) {
            return "Interview Ready";
        } else if (yearsExperience >= 2) {
            return "Application Under Review";
        } else {
            return "Rejected: must have 3 or more experience to be considered";
        }
    }
}