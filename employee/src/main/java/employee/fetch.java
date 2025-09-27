package employee;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class fetch {
public static void main(String[] args) {
	EntityManagerFactory e=Persistence.createEntityManagerFactory("employee");
	EntityManager em=e.createEntityManager();
	EntityTransaction trans=em.getTransaction();
	Query q=em.createQuery("select e from Employee e");
	List<Employee> emp=q.getResultList();
	for (Employee employee : emp) {
		System.out.println(employee.getDesignation()+" "+employee.getId()+" "+employee.getName());
	}
	 
	
}
}
