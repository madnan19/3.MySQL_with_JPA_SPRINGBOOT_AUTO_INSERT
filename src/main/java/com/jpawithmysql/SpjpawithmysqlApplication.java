package com.jpawithmysql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.jpawithmysql.entity.User;
import com.jpawithmysql.entity.dao.UserRepo;

@SpringBootApplication
public class SpjpawithmysqlApplication {

	public static void main(String[] args) {
		
		ApplicationContext context = SpringApplication.run(SpjpawithmysqlApplication.class, args);
	
		UserRepo repo = context.getBean(UserRepo.class);
	
		User user = new User();
		user.setName("Mohammed Numan");
		user.setCity("Dammam");
		user.setStatus("I am a Software Developer");
		
		User user2 = repo.save(user);
		
		System.out.println(user2);
	
	}

}
