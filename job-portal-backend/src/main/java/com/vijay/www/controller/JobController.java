package com.vijay.www.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vijay.www.entity.Job;
import com.vijay.www.service.JobService;

@RestController
public class JobController {

	private JobService jobService;
	public JobController(JobService jobService) {
		this.jobService = jobService;
	}
	@PostMapping("/jobs")
	public Job saveJob(@RequestBody Job job) {
		return jobService.saveJob(job);
	}
	@GetMapping("/jobs")
	public List<Job> getJob() {
		return jobService.getJob();
	}
	@GetMapping("/jobs/{id}")
	public Job getById(@PathVariable Long id) {
		return jobService.getById(id);
	}
	@PutMapping("/jobs/{id}")
	public Job updateJob(@PathVariable Long id,@RequestBody Job job) {
		return jobService.updateJob(id,job);
	}
	@DeleteMapping("/jobs/{id}")
	public String deleteJob(@PathVariable Long id) {
		return jobService.deleteJob(id);
	}
	 @GetMapping("/jobs/search")
	    public List<Job> searchJobs(@RequestParam String tittle) {
	        return jobService.searchJobs(tittle);
	    }
     @GetMapping("/jobs/company")
	 public List<Job> searchByCompany(@RequestParam String company){
    	 return jobService.searchByCompany(company);
     }
     
     @GetMapping("jobs/skills")
     public List<Job> searchBySkills(@RequestParam String skills) {
    	 return jobService.searchBySkills(skills);
     }
     
     @GetMapping("/jobs/salary")
     public List<Job> searchBySalary(@RequestParam Double salary){
    	 return jobService.searchBySalary(salary);
     }
     @GetMapping("/jobs/page")
     public Page<Job> getJobsWithPagination(
             @RequestParam(defaultValue = "0") int page,
             @RequestParam(defaultValue = "5") int size) {

         return jobService.getJobsWithPagination(page, size);
     }
     @GetMapping("/jobs/sort/salary")
     public List<Job> sortJobsBySalary() {
         return jobService.sortJobsBySalary();
     }
     @GetMapping("/jobs/sorted")
     public Page<Job> getJobsSortedAndPaginated(
             @RequestParam(defaultValue = "0") int page,
             @RequestParam(defaultValue = "5") int size) {

         return jobService.getJobsSortedAndPaginated(page, size);
     }
}




















