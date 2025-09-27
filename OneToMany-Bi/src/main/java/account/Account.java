package account;

import javax.persistence.Entity;import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Account {
	@Id
private long accid;
private String name;
private long phone;
@ManyToOne
@JoinColumn(name="my_bank_id")
private Bank bank;
public long getAccid() {
	return accid;
}
public void setAccid(long accid) {
	this.accid = accid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public long getPhone() {
	return phone;
}
public void setPhone(long phone) {
	this.phone = phone;
}
public Bank getBank() {
	return bank;
}
public void setBank(Bank bank) {
	this.bank = bank;
}


}
