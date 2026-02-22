package service;

import model.Application;

public class EvaluateApplication {

    public static String evaluate(Application app) {
        if (!app.hasResume) {
            return "Rejected: Resume Missing";
        }

        if (app.yearsExperience >= 4) {
            return "Interview Ready";
        } else if (app.yearsExperience >= 2) {
            return "Under Review";
        } else {
            return "Rejected: Not Enough Experience";
        }
    }
}
