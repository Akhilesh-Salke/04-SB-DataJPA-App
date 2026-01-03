package in.akhitech.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.akhitech.Repository.EmployeeRepository;
import in.akhitech.Repository.GetEmpIdAndName;
import in.akhitech.entity.EmployeeInfo;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository empRepo;

	public void getAllData() {
//		List<EmployeeInfo> list = empRepo.getData1();
		List<EmployeeInfo> list = empRepo.getData5();
		
		list.forEach(System.out::println);
	}
	public void getAllDataByID(Integer id) {
		List<EmployeeInfo> list = empRepo.getData2(id);
		
		list.forEach(System.out::println);
	}
	public void getAllDataByName(String name) {
		List<EmployeeInfo> list = empRepo.getData3(name);
		
		list.forEach(System.out::println);
	}
	public void getSomeData() {
		List<GetEmpIdAndName> list = empRepo.getData6();
		
		for(GetEmpIdAndName e : list) {
			System.out.println(e.getEmpId() + "  " + e.getEmpName());
		}
	}
}
