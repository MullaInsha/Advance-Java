import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Driver2 {
public static void main(String[] args) {
	ApplicationContext ac=new ClassPathXmlApplicationContext("config.xml");
	Name n = (Name) ac.getBean("myid");
	n.spell();
	Address ad=(Address) ac.getBean("myAddr");
	ad.addr();
	Phone p=(Phone) ac.getBean("myPhone");
	p.phone();
	
}
}
