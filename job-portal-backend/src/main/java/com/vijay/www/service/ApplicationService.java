package com.vijay.www.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vijay.www.entity.Application;
import com.vijay.www.entity.ApplicationRequest;
import com.vijay.www.entity.Job;
import com.vijay.www.exception.JobNotFoundException;
import com.vijay.www.repository.ApplicationRepository;
import com.vijay.www.repository.JobRepository;

@Service
public class ApplicationService {

	@Autowired
	private ApplicationRepository applicationRepository;
	
	@Autowired
	private JobRepository jobRepository;
	
	public Application saveApplication(ApplicationRequest request) {

	    boolean alreadyApplied =
	            applicationRepository.existsByEmailAndJob_Id(
	                    request.getEmail(),
	                    request.getJobId());

	    if (alreadyApplied) {
	        throw new RuntimeException(
	                "You have already applied for this job");
	    }

	    Job job = jobRepository.findById(request.getJobId())
	            .orElseThrow(() ->
	                new JobNotFoundException(
	                    "Job not found with id: " + request.getJobId()));

	    Application application = new Application();

	    application.setApplicantName(request.getApplicantName());
	    application.setEmail(request.getEmail());
	    application.setResume(request.getResume());
	    application.setJob(job);
	    application.setStatus("APPLIED");


	    return applicationRepository.save(application);
	}
	public List<Application> getAllApplications(){
		return applicationRepository.findAll();
	}
	public List<Application> getApplicationByJobId(Long jobId){
		return applicationRepository.findByJob_Id(jobId);
	}
	public Application getApplicationById(int id) {
		return applicationRepository.findById(id).orElseThrow(()->new JobNotFoundException("application not found with this id : "+id));
	}
	public Application updateStatus(int id, String status) {

	   if(!status.equals("APPLIED") && !status.equals("SHORTLISTED") && !status.equals("REJECTED")) {
		   throw new IllegalArgumentException("Invalid application status"); 
	   }
	   Application application = applicationRepository.findById(id).orElseThrow(()->new JobNotFoundException("application not found with this id : "));
	   application.setStatus(status);
	   return applicationRepository.save(application);
	}
	public String deleteApplication(int id) {

	    if (!applicationRepository.existsById(id)) {
	        throw new JobNotFoundException(
	                "Application not found with id: " + id);
	    }

	    applicationRepository.deleteById(id);

	    return "Application deleted successfully";
	}
	public List<Application> getApplicationsByStatus(String status) {
	    return applicationRepository.findByStatusIgnoreCase(status);
	}
	public long countApplicationsByJob(long jobId) {
	    return applicationRepository.countByJob_Id(jobId);
	}
	public long countApplicationsByStatus(String status) {
	    return applicationRepository.countByStatusIgnoreCase(status);
	}
}
