import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Driver {
public static void main(String[] args) {
	Resource r=new ClassPathResource("config.xml");
	BeanFactory bf=new XmlBeanFactory(r);
	Name n=(Name) bf.getBean("myid");
	n.spell();
}
}
