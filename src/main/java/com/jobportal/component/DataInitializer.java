package com.jobportal.component;

import com.jobportal.entity.Job;
import com.jobportal.entity.Role;
import com.jobportal.entity.User;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Autowired
    private JobService jobService;

    @Override
    public void run(String... args) throws Exception {
        if (userService.findAllUsers().isEmpty()) {
            // Create Admin
            User admin = new User();
            admin.setFullName("System Admin");
            admin.setEmail("admin@jobportal.com");
            admin.setPassword("admin123");
            admin.setRole(Role.ADMIN);
            userService.saveUser(admin);

            // Create Employer
            User employer = new User();
            employer.setFullName("Tech Corp");
            employer.setEmail("employer@jobportal.com");
            employer.setPassword("employer123");
            employer.setRole(Role.EMPLOYER);
            employer.setLocation("New York");
            userService.saveUser(employer);

            // Create Student
            User student = new User();
            student.setFullName("John Doe");
            student.setEmail("student@jobportal.com");
            student.setPassword("student123");
            student.setRole(Role.STUDENT);
            student.setSkills("Java, Spring Boot, React");
            userService.saveUser(student);

            // Create Sample Jobs
            Job job1 = new Job();
            job1.setTitle("Java Backend Developer");
            job1.setDescription("Looking for an experienced Java developer with Spring Boot knowledge.");
            job1.setSkillsRequired("Java, Spring Boot, MySQL");
            job1.setSalary("$80,000 - $120,000");
            job1.setLocation("Remote");
            job1.setCategory("Software Engineering");
            job1.setExperienceRequired("3+ Years");
            job1.setEmployer(employer);
            jobService.saveJob(job1);

            Job job2 = new Job();
            job2.setTitle("Frontend Engineer");
            job2.setDescription("We need a talented frontend engineer to build responsive UIs.");
            job2.setSkillsRequired("HTML, CSS, JavaScript, React");
            job2.setSalary("$70,000 - $100,000");
            job2.setLocation("New York");
            job2.setCategory("Web Development");
            job2.setExperienceRequired("2+ Years");
            job2.setEmployer(employer);
            jobService.saveJob(job2);
        }
    }
}
