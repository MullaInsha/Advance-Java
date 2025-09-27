package Car_Engine;

public class Engine {
int cc;
String type;
public Engine(int cc, String type) {
	super();
	this.cc = cc;
	this.type = type;
}
public void display() {
	System.out.println(cc);
	System.out.println(type);
}
}
