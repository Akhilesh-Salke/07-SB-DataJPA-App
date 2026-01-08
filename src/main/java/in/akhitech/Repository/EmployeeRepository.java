package in.akhitech.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

//import java.util.List;

//import org.springframework.data.jpa.repository.Query;

import in.akhitech.entity.EmployeeInfo;

public interface EmployeeRepository extends JpaRepository<EmployeeInfo,Integer>{
	
}
