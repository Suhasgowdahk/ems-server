package net.shk.ems.mapper;

import net.shk.ems.dto.EmployeeDto;
import net.shk.ems.entity.Employee;

public class EmployeeMapper {
    public static EmployeeDto mapTOEmployeeDto(Employee employee){
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }
    public static Employee mapToEmployee(EmployeeDto employeeDto) {
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}
