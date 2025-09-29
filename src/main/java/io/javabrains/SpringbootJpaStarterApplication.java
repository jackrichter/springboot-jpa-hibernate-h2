package io.javabrains;

import io.javabrains.model.Employee;
import io.javabrains.repository.EmployeeRepository;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

@SpringBootApplication
@EnableTransactionManagement
public class SpringbootJpaStarterApplication {

//    @PersistenceUnit
//    private EntityManagerFactory emf;

//    @PersistenceContext
//    private EntityManager em;

    @Autowired
    private EmployeeRepository employeeRepository;

	public static void main(String[] args) {

        SpringApplication.run(SpringbootJpaStarterApplication.class, args);
	}

//    @PostConstruct
//    public void start() {
//        // Example of the simplest persistence steps in Spring Boot (analog to java/java ee except for the injection of emf)
//        Employee e = new Employee();
//        e.setAge(20);
//        e.setName("Foo Bar");
//        e.setSsn("1234");
//        e.setDob(new Date());
//
//        EntityManager em = emf.createEntityManager();
//
           // Imperative Transaction Handling
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//        em.persist(e);
//        tx.commit();
//
//        em.close();
//    }
    @PostConstruct
    public void start() {
        // Using Spring Boot capabilities and semantics, thus moving away from Jpa semantics
        createEmp();
        Employee emp = findEmpById(1);
        Employee updatedEmployee = updateEmployee(emp);
        System.out.println(updatedEmployee.getName());
    }

    private Employee findEmpById(Integer id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isPresent()) {
            System.out.println(employee.get());
        }
        return employee.get();
    }

    @Transactional
    protected Employee updateEmployee(Employee emp) {
        // OBS! We Must Enable Transaction Management and annotate with Transactional so that
        // Spring Boot handles Transactions when DB state gets changed (create</update/delete)
        // This is called Declarative Transaction Handling (as opposed to Imperative Transaction done in Java/Java EE)
        emp.setName("Updated " + emp.getName());
        return employeeRepository.save(emp);
    }

    @Transactional
    protected void createEmp() {
        Employee e = new Employee();
        e.setAge(20);
        e.setName("Foo Bar");
        e.setSsn("1234");
        e.setDob(new Date());
        employeeRepository.save(e);
    }
}
