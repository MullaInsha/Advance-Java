package mobile;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Base {
	
@Autowired(required=false)
@Qualifier(value="iphone")
//Mobile mobile;
Mob Mob;
 

//@Autowired
//public Base(Mobile mobile) {
//	
//	this.mobile = mobile;
//}


public void use() {
	System.out.println("using mobile");
	//mobile.ring();
	Mob.ring();
}


//public Mobile getMobile() {
//	return mobile;
//}
//
//@Autowired
//public void setMobile(Mobile mobile) {
//	this.mobile = mobile;
//}
}
