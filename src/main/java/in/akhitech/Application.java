package in.akhitech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.akhitech.service.EmployeeService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		
		EmployeeService empSer = context.getBean(EmployeeService.class);
		
//		empSer.getAllData();
//		empSer.getAllDataByID(111);
//		empSer.getAllDataByName("Radha");
		empSer.getSomeData();
	}

}
