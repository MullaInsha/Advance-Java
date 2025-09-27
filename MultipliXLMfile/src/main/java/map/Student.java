package map;

import java.util.Map;
import java.util.Map.Entry;

public class Student {
private String name;
private String email;
private Map<String,Double> map;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public Map<String, Double> getMap() {
	return map;
}
public void setMap(Map<String, Double> map) {
	this.map = map;
}

public void detail() {
	System.out.println(name);
	System.out.println(email);
	for (Entry<String, Double> m : map.entrySet()) {
		System.out.println(m);
		
	}
}
}
