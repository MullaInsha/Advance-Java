package employee;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Id;
import javax.persistence.Persistence;

@Entity
class Employee{
	@Id
	private int id;
	private String name;
	private String designation;
	public Employee() {
		
		
	}
	public Employee(int i, String string, String string2) {
		setId(i);
		setName(string);
		setDesignation(string2);
		
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	
	
}

public class insert {

public static void main(String[] args) {
	EntityManagerFactory e=Persistence.createEntityManagerFactory("employee");
	EntityManager em=e.createEntityManager();
	EntityTransaction trans=em.getTransaction();
	
	Employee p=new Employee(3,"Huzaifa","managers");
	 trans.begin();
	 em.persist(p);
	 trans.commit();
}
}
