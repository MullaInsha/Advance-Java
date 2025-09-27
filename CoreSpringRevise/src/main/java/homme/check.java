package homme;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

public class check implements Shine{
	
	
	public void test() {
		System.out.println("checking from check");
		
	}

}
