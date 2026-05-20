package com.jobportal.controller;

import com.jobportal.entity.Application;
import com.jobportal.entity.ApplicationStatus;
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

import java.util.List;

@Controller
@RequestMapping("/employer")
public class EmployerController {

    @Autowired
    private JobService jobService;

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private UserService userService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User employer = userService.findById(userDetails.getId());
        List<Job> jobs = jobService.findJobsByEmployer(employer);
        model.addAttribute("jobs", jobs);
        model.addAttribute("jobCount", jobs.size());
        return "employer/dashboard";
    }

    @GetMapping("/post-job")
    public String postJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "employer/post-job";
    }

    @PostMapping("/post-job")
    public String postJob(@ModelAttribute("job") Job job, @AuthenticationPrincipal CustomUserDetails userDetails) {
        User employer = userService.findById(userDetails.getId());
        job.setEmployer(employer);
        jobService.saveJob(job);
        return "redirect:/employer/jobs?success";
    }

    @GetMapping("/jobs")
    public String viewJobs(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User employer = userService.findById(userDetails.getId());
        model.addAttribute("jobs", jobService.findJobsByEmployer(employer));
        return "employer/jobs";
    }

    @GetMapping("/job/delete/{id}")
    public String deleteJob(@PathVariable("id") Long id) {
        jobService.deleteJob(id);
        return "redirect:/employer/jobs?deleted";
    }

    @GetMapping("/job/applicants/{id}")
    public String viewApplicants(@PathVariable("id") Long jobId, Model model) {
        Job job = jobService.findById(jobId);
        List<Application> applications = applicationService.findByJob(job);
        model.addAttribute("job", job);
        model.addAttribute("applications", applications);
        return "employer/view-applicants";
    }

    @PostMapping("/application/status/{id}")
    public String updateApplicationStatus(@PathVariable("id") Long appId, 
                                          @RequestParam("status") ApplicationStatus status,
                                          @RequestParam("jobId") Long jobId) {
        applicationService.updateApplicationStatus(appId, status);
        return "redirect:/employer/job/applicants/" + jobId + "?updated";
    }
}
