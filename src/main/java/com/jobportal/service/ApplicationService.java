package com.jobportal.service;

import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.entity.ApplicationStatus;
import java.util.List;

public interface ApplicationService {
    Application saveApplication(Application application);
    Application findById(Long id);
    List<Application> findByStudent(User student);
    List<Application> findByJob(Job job);
    boolean hasApplied(User student, Job job);
    void updateApplicationStatus(Long id, ApplicationStatus status);
}
