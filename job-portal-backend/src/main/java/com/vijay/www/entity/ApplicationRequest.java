package com.vijay.www.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationRequest {
	
	private String applicantName;
	private String email;
	private String resume;
	private Long jobId;

}
