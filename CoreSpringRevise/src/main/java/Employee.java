import java.util.List;
import java.util.Map;

public class Employee {
//	List<Mobile> l;
	Map<Integer,Mobile> m;
	
	

	public Map<Integer, Mobile> getM() {
		return m;
	}



	public void setM(Map<Integer, Mobile> m) {
		this.m = m;
	}



	public void test() {
		System.out.println("Testing jkkm");
		for (Map.Entry<Integer,Mobile> map :m.entrySet()) {
			System.out.println(map.getKey());
			System.out.println(map.getValue().getName());
			System.out.println(map.getValue().getPrice());
		}
		
//		for (Mobile mobile : l) {
//		mobile.go(); 
//		}
	}

//	public List<Mobile> getL() {
//		return l;
//	}
//
//	public void setL(List<Mobile> l) {
//		this.l = l;
//	}
}
