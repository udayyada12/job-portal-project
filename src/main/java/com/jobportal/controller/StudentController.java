package com.jobportal.controller;

import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.security.CustomUserDetails;
import com.jobportal.service.ApplicationService;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private JobService jobService;

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private UserService userService;

    public static String UPLOAD_DIRECTORY = System.getProperty("user.dir") + "/uploads";

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User student = userService.findById(userDetails.getId());
        List<Application> applications = applicationService.findByStudent(student);
        model.addAttribute("applications", applications);
        model.addAttribute("appCount", applications.size());
        return "student/dashboard";
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User student = userService.findById(userDetails.getId());
        model.addAttribute("user", student);
        return "student/profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute("user") User userDetailsToUpdate, 
                                @RequestParam("resumeFile") MultipartFile file,
                                @AuthenticationPrincipal CustomUserDetails userDetails) throws IOException {
        User student = userService.findById(userDetails.getId());
        student.setFullName(userDetailsToUpdate.getFullName());
        student.setPhone(userDetailsToUpdate.getPhone());
        student.setSkills(userDetailsToUpdate.getSkills());
        student.setEducation(userDetailsToUpdate.getEducation());
        student.setExperience(userDetailsToUpdate.getExperience());
        student.setLocation(userDetailsToUpdate.getLocation());

        if (!file.isEmpty()) {
            Path fileNameAndPath = Paths.get(UPLOAD_DIRECTORY, file.getOriginalFilename());
            Files.createDirectories(fileNameAndPath.getParent());
            Files.write(fileNameAndPath, file.getBytes());
            student.setResumeFileName(file.getOriginalFilename());
        }

        userService.saveUser(student);
        return "redirect:/student/profile?success";
    }

    @GetMapping("/jobs")
    public String viewJobs(Model model) {
        model.addAttribute("jobs", jobService.findAllJobs());
        return "student/jobs";
    }

    @GetMapping("/job/{id}")
    public String viewJobDetails(@PathVariable("id") Long id, Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        Job job = jobService.findById(id);
        User student = userService.findById(userDetails.getId());
        boolean hasApplied = applicationService.hasApplied(student, job);
        
        model.addAttribute("job", job);
        model.addAttribute("hasApplied", hasApplied);
        return "student/job-details";
    }

    @PostMapping("/apply/{id}")
    public String applyForJob(@PathVariable("id") Long jobId, @AuthenticationPrincipal CustomUserDetails userDetails) {
        Job job = jobService.findById(jobId);
        User student = userService.findById(userDetails.getId());

        if (!applicationService.hasApplied(student, job)) {
            Application application = new Application();
            application.setJob(job);
            application.setStudent(student);
            applicationService.saveApplication(application);
        }
        
        return "redirect:/student/applications?success";
    }

    @GetMapping("/applications")
    public String viewApplications(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User student = userService.findById(userDetails.getId());
        model.addAttribute("applications", applicationService.findByStudent(student));
        return "student/applications";
    }
}
