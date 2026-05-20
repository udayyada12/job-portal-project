package com.jobportal.service;

import com.jobportal.entity.Application;
import com.jobportal.entity.ApplicationStatus;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private EmailService emailService;

    @Override
    public Application saveApplication(Application application) {
        return applicationRepository.save(application);
    }

    @Override
    public Application findById(Long id) {
        return applicationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Application> findByStudent(User student) {
        return applicationRepository.findByStudent(student);
    }

    @Override
    public List<Application> findByJob(Job job) {
        return applicationRepository.findByJob(job);
    }

    @Override
    public boolean hasApplied(User student, Job job) {
        Optional<Application> app = applicationRepository.findByStudentAndJob(student, job);
        return app.isPresent();
    }

    @Override
    public void updateApplicationStatus(Long id, ApplicationStatus status) {
        Application app = findById(id);
        if (app != null) {
            app.setStatus(status);
            applicationRepository.save(app);
            
            if (status == ApplicationStatus.SHORTLISTED || status == ApplicationStatus.REJECTED) {
                String toEmail = app.getStudent().getEmail();
                String studentName = app.getStudent().getFullName();
                String jobTitle = app.getJob().getTitle();
                String companyName = app.getJob().getEmployer().getFullName();
                
                emailService.sendApplicationStatusUpdate(toEmail, studentName, jobTitle, companyName, status.name().toLowerCase());
            }
        }
    }
}
