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
	 StudentId studentId = new StudentId();
     studentId.setId(102);  // Set the ID part of the composite key
     studentId.setEmail("inasha@gamil"); 
	student st=em.find(student.class, studentId);
	
	if(st!=null) {
	st.setName("samiha");
//	StudentId sid = st.getSid();
//	sid.setId(11);
//	sid.setEmail("sami@gmail.com");
//	st.setSid(sid);
	em.merge(st);
	
//	System.out.println("id"+sid.getId());
//	System.out.println("name"+sid.getEmail());
	
	et.commit();
	}
	else {
		System.out.println("not found");
	}
}
}
