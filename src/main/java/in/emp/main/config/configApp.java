package in.emp.main.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.emp.main.bean.Employee;

@Configuration
public class configApp {
	@Bean
	public CommandLineRunner cmdLineRunner() {
		return new CommandLineRunner() {

			@Override
			public void run(String... args) throws Exception {
				employee1().displayEmployeeDeatails();
				System.out.println("_____________________________");
				employee2().displayEmployeeDeatails();
				System.out.println("_____________________________");
				employee3().displayEmployeeDeatails();
			}
		};
		
	}
	@Bean
	Employee employee1() {
		return new Employee(101,"Vishal",23,30000);
	}
	
	@Bean
	Employee employee2() {
		return new Employee(102,"Ankit",25,20000);
	}
	@Bean
	Employee employee3() {
		return new Employee(103,"Ram",18,10000);
	}
}
