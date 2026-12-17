package com.vijay.www.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.vijay.www.entity.Job;
import com.vijay.www.exception.JobNotFoundException;
import com.vijay.www.repository.JobRepository;

@Service
public class JobService {
	
	private JobRepository jobRepository;
	public JobService(JobRepository jobRepository) {
		this.jobRepository=jobRepository;
	}
	public Job saveJob(Job job) {
		return jobRepository.save(job);
	}
	public List<Job> getJob(){
		return jobRepository.findAll();
	}
	public Job getById(Long id) {
		return jobRepository.findById(id).orElseThrow(()->new JobNotFoundException("job not found by this id : "+id));
	}
	public Job updateJob(Long id,Job job) {
		Job savedJob = jobRepository.findById(id).orElseThrow(()->new JobNotFoundException("job not found with this id : "+id));
		if(savedJob!=null) {
		savedJob.setTittle(job.getTittle());
		savedJob.setDescription(job.getDescription());
		savedJob.setCompany(job.getCompany());
		savedJob.setSalary(job.getSalary());
		savedJob.setSkills(job.getSkills());
		return jobRepository.save(savedJob);
		}
		return null;
	}
	public String deleteJob(Long id) {
		if(!jobRepository.existsById(id)) {
			throw new JobNotFoundException("job not found with this id : "+id);
		}
		jobRepository.deleteById(id);
		return "job deleted successfully";
	}
	 public List<Job> searchJobs(String tittle) {
	        return jobRepository.findByTittleContainingIgnoreCase(tittle);
	    }
	 
	 public List<Job> searchByCompany(String company){
		 return jobRepository.findByCompanyContainingIgnoreCase(company);
	 }
	 
	 public List<Job> searchBySkills(String skills){
		 return jobRepository.findBySkillsContainingIgnoreCase(skills);
	 }
	 public List<Job> searchBySalary(Double salary){
		 return jobRepository.findBySalaryGreaterThanEqual(salary);
	 }
	 public Page<Job> getJobsWithPagination(int page, int size) {
		    Pageable pageable = PageRequest.of(page, size);
		    return jobRepository.findAll(pageable);
		}
	 public List<Job> sortJobsBySalary() {
		    return jobRepository.findAll(
		            Sort.by(Sort.Direction.DESC, "salary"));
		}
	 public Page<Job> getJobsSortedAndPaginated(int page, int size) {

		    Pageable pageable = PageRequest.of(
		            page,
		            size,
		            Sort.by(Sort.Direction.DESC, "salary")
		    );

		    return jobRepository.findAll(pageable);
		}
}






















