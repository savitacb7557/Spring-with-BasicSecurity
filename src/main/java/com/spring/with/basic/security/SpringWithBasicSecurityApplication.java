package com.spring.with.basic.security;


/*to make Rest API as Secure we can have basic approach that is while creating any of the spring project
 * you can add "Spring Security" dependency along with spring web and spring devTools
 * then add the remaining procedure such as creating controller class, then annotating it with @RestController and its method with @GetMapping("endpoint")
 * once you start the server then in console you will get one generated pwd
 * in browser open http://localhost:port num/endPoint then it will ask for user cred
 * enter username as "user" and add that generated pwd and signin
 */
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



/*how does the password will get generate?
 * In Springboot, we have default java class(SecurityProperties.java)
 * in this class it is having username as user and password as UUID.randomUUID().toString()
 * based on this pattern it will generate the random pwd
 */

/*THis approach is not acceptible, as even for demo projects/simple projects we will get diff pwd each time when we refresh the project/restart the project
 * the developer has to check the pwd,everytime,note down then he can use it.
 * we can avoid this approach by defining username and pwd in application.property itself
 */
@SpringBootApplication
public class SpringWithBasicSecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringWithBasicSecurityApplication.class, args);
	}

}
