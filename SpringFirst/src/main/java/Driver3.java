import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver3 {
	public static void main(String[] args) {
		ConfigurableApplicationContext ca=new ClassPathXmlApplicationContext("config.xml");
		Name n=(Name) ca.getBean("myid");
		n.spell();
	}
 
}
