
package com.example.demo.config;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class EligibilityService {

    private final CampanyConfig campanyConfig;
    private final StudentConding studentConding;

    public EligibilityService(CampanyConfig campanyConfig,
                              StudentConding studentConding) {

        this.campanyConfig = campanyConfig;
        this.studentConding = studentConding;
    }

    @PostConstruct
    public void checkEligibility() {

        System.out.println("\n===== PLACEMENT ELIGIBILITY =====");
        System.out.println("Company: " + campanyConfig.getName());

        for (Student student : studentConding.getStudents()) {

            // DEBUGGING: Print configuration values
            System.out.println("\nStudent: " + student.getName());

            System.out.println("Registration: "
                    + campanyConfig.isRegistrationAllowed());

            System.out.println("Student CGPA: " + student.getCgpa());
            System.out.println("Minimum CGPA: " + campanyConfig.getMinCgpa());

            System.out.println("Student Backlogs: " + student.getBacklogs());
            System.out.println("Maximum Backlogs: " + campanyConfig.getMaxBacklogs());

            System.out.println("Student Branch: " + student.getBranch());
            System.out.println("Eligible Branches: "
                    + campanyConfig.getEligibleBranches());

            // ELIGIBILITY LOGIC
            boolean eligible =
                    campanyConfig.isRegistrationAllowed()
                            && student.getCgpa() >= campanyConfig.getMinCgpa()
                            && student.getBacklogs() <= campanyConfig.getMaxBacklogs()
                            && campanyConfig.getEligibleBranches()
                            .contains(student.getBranch());

            System.out.println("RESULT: "
                    + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        }
    }
}
