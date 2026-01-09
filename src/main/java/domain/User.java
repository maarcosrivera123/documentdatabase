package domain;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
public class User {

	private String name;
	//Time of creation of the user
	private Instant createdAt;
	//The money the user has in his account
	private double balance;
	
	private String email;
	
	private String country;

}
