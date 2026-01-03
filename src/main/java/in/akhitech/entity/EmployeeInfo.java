package in.akhitech.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class EmployeeInfo {
	
	@Id
	private Integer empId;
	private String empName;
	private Double salary;
	private Integer age;
	
}
