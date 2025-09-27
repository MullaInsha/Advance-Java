package first;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class find {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("kashinath");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	et.begin();
	student st=em.find(student.class, 1);
	et.commit();
	if(st!=null) {
	System.out.println("id"+st.getId());
	System.out.println("name"+st.getName());
	}
	else {
		System.out.println("not found");
	}
}
}
