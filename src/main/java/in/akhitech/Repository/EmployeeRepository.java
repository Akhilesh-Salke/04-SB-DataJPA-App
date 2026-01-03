package in.akhitech.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import in.akhitech.entity.EmployeeInfo;

public interface EmployeeRepository extends CrudRepository<EmployeeInfo,Integer>{
	
	//HQL Queries
	
		//Queries for all data
	@Query("from EmployeeInfo")
	public List<EmployeeInfo> getData1();
	
	@Query("from EmployeeInfo where empId=:id")
	public List<EmployeeInfo> getData2(Integer id);
	
	@Query("from EmployeeInfo where empName=:name")
	public List<EmployeeInfo> getData3(String name);
	
		//Query for specific data(Need to create 'Interface')
	@Query("select e.empId as empId, e.empName as empName from EmployeeInfo e")
	public List<GetEmpIdAndName> getData4();
	
	
	//SQL Queries
		//Queries for all data
	@Query(value="select * from employee_info" , nativeQuery=true)
	public List<EmployeeInfo> getData5();

		//Query for specific data
	@Query(value="select emp_id as empId, emp_name as empName from employee_info e" , nativeQuery = true)
	public List<GetEmpIdAndName> getData6();
}
