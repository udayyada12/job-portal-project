package com.jobportal.service;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import java.util.List;

public interface JobService {
    Job saveJob(Job job);
    Job findById(Long id);
    List<Job> findAllJobs();
    List<Job> findJobsByEmployer(User employer);
    List<Job> searchJobs(String keyword);
    void deleteJob(Long id);
}
