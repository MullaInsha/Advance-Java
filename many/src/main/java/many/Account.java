package many;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Account {
@Id
private int aid;
private String name;
public int getAid() {
	return aid;
}

public void setAid(int aid) {
	this.aid = aid;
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

public List<bank> getBank() {
	return bank;
}

public void setBank(List<bank> bank) {
	this.bank = bank;
}

private String email;

@ManyToMany(mappedBy="account")
List<bank> bank;
}
