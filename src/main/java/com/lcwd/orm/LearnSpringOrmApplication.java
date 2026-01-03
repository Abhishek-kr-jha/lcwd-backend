package com.lcwd.orm;

import com.lcwd.orm.entities.User;
import com.lcwd.orm.services.UserService;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class LearnSpringOrmApplication  implements CommandLineRunner {


	@Autowired
	private UserService userService;

	private  Logger logger = LoggerFactory.getLogger(LearnSpringOrmApplication.class);


	public static void main(String[] args) {
		SpringApplication.run(LearnSpringOrmApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		User user = new User();
//		user.setName("Abhishek");
//		user.setAge(27);
//		user.setCity("kolkata");
//		User savedUser = userService.saveUser(user);
//		System.out.println(savedUser);

//		get single user
//	List<User> users = 	userService.getAllUsers();
//	logger.info("users size is {} ", users.size());
//	logger.info("users : {}", users);
		// update the user
//		User user = new User();
//		user.setName("Abhishek kumar jHa");
//		user.setAge(29);
//		user.setCity("Bangalore");
//
//		delte the user
//		User updatedUser = userService.updateUser(user, 102);
//		logger.info("updated user : {}", updatedUser);
//
//		userService.deleteUser(102);



	}
}
