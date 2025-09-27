package first;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class update {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("kashinath");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	et.begin();
	student st=em.find(student.class, 2);
	
	if(st!=null) {
	st.setName("samiha");
	st.setEmail("sami@gmail.com");
	em.merge(st);
	
	System.out.println("id"+st.getId());
	System.out.println("name"+st.getEmail());
	
	et.commit();
	}
	else {
		System.out.println("not found");
	}
}
}
