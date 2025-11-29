package com.example.worknest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;

//first -- This is main file from where program will start and the base package is com.example.worknest
@SpringBootApplication
public class WorkNestApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorkNestApplication.class, args);
	}

}

// Like wise in java we have jvm  so here in spring we have spring container which manages the life cycle  
// so in this base package itself create sub packages  and annotation with the help of these annotation which will be auto detected by the spring container
/*
1) controller  -- Apis /endpoints   @Controller --- MVC design pattern provided by spring framework
2) model/entity /bean -- class (properties(attributes) / getter/setter / toString method  there is no main method  @Entity
3) repository -- @Repository -- help to connect with the backend to perform crud operations(save , delete , update and view)
4) security -- @SecurityConfig -- for authentication from backend
5) service -- @Service -- Business Logic

*/

/* first we have created three types of controller on the basis of request type given by the client 
 * 1. AuthController -- > For Login /Register type of request (http://localhost:8080/login , http://localhost:8080/register)
 * 2. AdminController --> @RequestMapping("/admin") for eg: (http://localhost:8080/admin/
 * 3. UserTaskController --> @RequestMapping("/user") for eg: (http://localhost:8080/user)
 */