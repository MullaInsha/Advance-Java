package mobile;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class Samsung implements Mob {
	public void ring() {
		System.out.println("Ringig");
	}

}
