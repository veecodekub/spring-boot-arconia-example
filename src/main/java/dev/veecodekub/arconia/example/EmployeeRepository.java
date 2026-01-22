package dev.veecodekub.arconia.example;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {

    List<Employee> findByDepartmentId(int departmentId);

    List<Employee> findByOrganizationId(int organizationId);

}