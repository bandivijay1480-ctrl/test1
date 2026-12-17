package com.vijay.www.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vijay.www.entity.Job;
import com.vijay.www.repository.ApplicationRepository;
import com.vijay.www.repository.JobRepository;


@Service
public class DashboardService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    public Map<String, Long> getDashboardSummary() {

        Map<String, Long> summary = new LinkedHashMap<>();

        summary.put("totalJobs", jobRepository.count());

        summary.put("totalApplications",
                applicationRepository.count());

        summary.put("shortlistedApplications",
                applicationRepository.countByStatusIgnoreCase("SHORTLISTED"));

        summary.put("rejectedApplications",
                applicationRepository.countByStatusIgnoreCase("REJECTED"));

        return summary;
    }



public Map<String, Long> getApplicationsCountByJob() {

    Map<String, Long> result = new LinkedHashMap<>();

    List<Job> jobs = jobRepository.findAll();

    for (Job job : jobs) {

        long count =
                applicationRepository.countByJob_Id(job.getId());

        String title = job.getTittle();

        if (title == null || title.trim().isEmpty()) {
            title = "Job ID " + job.getId();
        }

        result.put(title, count);
    }

    System.out.println("Dashboard service completed");

    return result;
}

public List<Job> getJobsWithoutApplications() {

    List<Job> jobs = jobRepository.findAll();

    List<Job> result = new java.util.ArrayList<>();

    for (Job job : jobs) {

        long count =
                applicationRepository.countByJob_Id(job.getId());

        if (count == 0) {
            result.add(job);
        }
    }

    return result;
}
}
