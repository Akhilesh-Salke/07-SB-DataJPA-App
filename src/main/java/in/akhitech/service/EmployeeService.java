package in.akhitech.service;

import java.util.List;

//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import in.akhitech.Repository.EmployeeRepository;
//import in.akhitech.Repository.GetEmpIdAndName;
//import in.akhitech.entity.EmployeeInfo;
import in.akhitech.entity.EmployeeInfo;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository empRepo;

	public void qbe() {
		EmployeeInfo emp = new EmployeeInfo();
		emp.setEmpName("Radha");
		emp.setAge(70);
		
		Example<EmployeeInfo> of = Example.of(emp);
		List<EmployeeInfo> l = empRepo.findAll(of);
		
		l.forEach(System.out::println);
	}
}
