package person;

import java.util.List;

public class Person {

	private String name;
	private String email;
	
	private List<String> account;
	
	
	public void details() {
		System.out.println(name);
		System.out.println(email);
		for (String acc : account) {
			System.out.println(acc);
		}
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

	public List<String> getAccount() {
		return account;
	}

	public void setAccount(List<String> account) {
		this.account = account;
	}
}
