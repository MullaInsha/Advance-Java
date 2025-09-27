//package table;
//
//import java.time.LocalDate;
//
//import javax.persistence.Column;
//import javax.persistence.Entity;
//import javax.persistence.GeneratedValue;
//import javax.persistence.GenerationType;
//import javax.persistence.Id;
//
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.UpdateTimestamp;
//
//@Entity
//public class student {
//@Id
//@GeneratedValue(strategy=GenerationType.AUTO)
//private int id;
////@Column(name="SName")
//private String name;
//
//
//@Column(unique=true)
//private String email;
//
//@Column(updatable=true,nullable=false)
//private String addr;
//
//
//@Column(insertable=false)
//private String phone;
//
//
//@CreationTimestamp 
//private LocalDate create;
//
//@UpdateTimestamp
//private LocalDate update;
//
//public int getId() {
//	return id;
//}
//
//public void setId(int id) {
//	this.id = id;
//}
//
//public String getName() {
//	return name;
//}
//
//public void setName(String name) {
//	this.name = name;
//}
//
//public String getEmail() {
//	return email;
//}
//
//public void setEmail(String email) {
//	this.email = email;
//}
//
//public String getAddr() {
//	return addr;
//}
//
//public void setAddr(String addr) {
//	this.addr = addr;
//}
//
//public String getPhone() {
//	return phone;
//}
//
//public void setPhone(String phone) {
//	this.phone = phone;
//}
//
//public LocalDate getCreate() {
//	return create;
//}
//
//public void setCreate(LocalDate create) {
//	this.create = create;
//}
//
//public LocalDate getUpdate() {
//	return update;
//}
//
//public void setUpdate(LocalDate update) {
//	this.update = update;
//}
//}
package table;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="Student_detail")
public class Student {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int id;

    private String name;

    @Column(unique=true)
    private String email;

    @Column(nullable=false)
    private String addr;

    
    @Column(insertable=false)
    private String phone;

   

	@CreationTimestamp 
	@Column(insertable=true)
    private LocalDateTime lcreate;

    @UpdateTimestamp
    private LocalDateTime update;

    // Getters and setters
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddr() {
        return addr;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
 
	public LocalDateTime getLcreate() {
		return lcreate;
	}

	public void setLcreate(LocalDateTime lcreate) {
		this.lcreate = lcreate;
	}

	public LocalDateTime getUpdate() {
		return update;
	}

	public void setUpdate(LocalDateTime update) {
		this.update = update;
	}
  
}
