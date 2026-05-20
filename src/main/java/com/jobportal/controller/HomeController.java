package com.jobportal.controller;

import com.jobportal.entity.Job;
import com.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private JobService jobService;

    @GetMapping("/")
    public String home(Model model) {
        List<Job> latestJobs = jobService.findAllJobs();
        if (latestJobs.size() > 6) {
            latestJobs = latestJobs.subList(0, 6);
        }
        model.addAttribute("jobs", latestJobs);
        return "index";
    }

    @GetMapping("/search")
    public String search(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Job> searchResults = jobService.searchJobs(keyword);
        model.addAttribute("jobs", searchResults);
        model.addAttribute("keyword", keyword);
        return "index";
    }
}
