package com.vijay.www.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vijay.www.entity.Job;
import com.vijay.www.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public Map<String, Long> getDashboardSummary() {
        return dashboardService.getDashboardSummary();
    }


@GetMapping("/applicationsByJob")
public Map<String, Long> getApplicationsCountByJob() {

    System.out.println("Applications-by-job endpoint called");

    return dashboardService.getApplicationsCountByJob();
}
@GetMapping("/test")
public String testDashboard() {
    return "Dashboard working";
}

@GetMapping("/jobs-without-applications")
public List<Job> getJobsWithoutApplications() {
    return dashboardService.getJobsWithoutApplications();
}
}