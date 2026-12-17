package com.vijay.www.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vijay.www.entity.Application;
import com.vijay.www.entity.ApplicationRequest;
import com.vijay.www.service.ApplicationService;

@RestController
public class ApplicationController {
   @Autowired
   private ApplicationService applicationService;
   
   @PostMapping("/applications")
   public Application saveApplication(@RequestBody ApplicationRequest request) {
	   return applicationService.saveApplication(request);
   }
   @GetMapping("/applications")
   public List<Application> getAllApplications(){
	   return applicationService.getAllApplications();
   }
   @GetMapping("/applications/job/{jobId}")
   public List<Application> getApplicationByJobId(@PathVariable Long jobId){
	   return applicationService.getApplicationByJobId(jobId);
   }
   @GetMapping("/applications/{id}")
   public Application getApplicationById(@PathVariable int id) {
	   return applicationService.getApplicationById(id);
   }
   @PutMapping("/applications/{id}/status")
   public Application updateStatus(
           @PathVariable int id,
           @RequestParam String status) {

       return applicationService.updateStatus(id, status);
   }
   @DeleteMapping("/applications/{id}")
   public String deleteApplication(@PathVariable int id) {
       return applicationService.deleteApplication(id);
   }
   @GetMapping("/applications/status")
   public List<Application> getApplicationsByStatus(
           @RequestParam String status) {

       return applicationService.getApplicationsByStatus(status);
   }
   @GetMapping("/applications/job/{jobId}/count")
   public long countApplicationsByJob(@PathVariable int jobId) {
       return applicationService.countApplicationsByJob(jobId);
   }
   @GetMapping("/applications/status/count")
   public long countApplicationsByStatus(@RequestParam String status) {
       return applicationService.countApplicationsByStatus(status);
   }
}
