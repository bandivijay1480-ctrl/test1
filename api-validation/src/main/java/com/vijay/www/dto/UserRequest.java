package com.vijay.www.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserRequest {
	
	@NotNull
	private String name;
	
    @Email
	private String email;
    
    @Pattern(regexp="^\\d{10}")
    private String phone;
    
    @Min(10)
    @Max(30)
    private Integer age;
    
    @NotNull
    private String gender;
    
    @NotBlank
    private String nationality;
}
