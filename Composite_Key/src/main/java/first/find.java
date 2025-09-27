
package first;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class find {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("kashinath");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        
        // Begin transaction
        et.begin();
        
        // Create an instance of StudentId (composite key)
        StudentId studentId = new StudentId();
        studentId.setId(102);  // Set the ID part of the composite key
        studentId.setEmail("inasha@gamil");  // Set the email part of the composite key
        
        // Use the composite key to find the student
        student st = em.find(student.class, studentId);
        
        // Commit the transaction
        et.commit();
        
        if (st != null) {
            StudentId sid = st.getSid();
             System.out.println("id: " + sid.getId());
            System.out.println("name: " + st.getName());
        } else {
            System.out.println("not found");
        }
        
        // Close EntityManager and EntityManagerFactory
        em.close();
        emf.close();
    }
}
