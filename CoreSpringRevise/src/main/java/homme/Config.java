package homme;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages="homme")
public class Config {
	@Bean(name="go")
	@Scope(value="prototype")
  public Student s() {
		return new Student();
	}
}
