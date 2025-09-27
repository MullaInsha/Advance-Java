package mobile;

import org.springframework.stereotype.Component;

@Component
public class Iphone implements Mob{
public void ring() {
	System.out.println("iphone is ringing");
}
}
