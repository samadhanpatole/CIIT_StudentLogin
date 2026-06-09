package mypackage.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.*;
@Entity
@Table(name="tblrole")
public class Roles {
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY )
	private  int role_id;
	private String role_name;
	
	@OneToMany(mappedBy = "roles",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<Users> users;

	public Roles() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Roles(int role_id, String role_name, List<Users> users) {
		super();
		this.role_id = role_id;
		this.role_name = role_name;
		this.users = users;
	}

	public int getRole_id() {
		return role_id;
	}

	public void setRole_id(int role_id) {
		this.role_id = role_id;
	}

	public String getRole_name() {
		return role_name;
	}

	public void setRole_name(String role_name) {
		this.role_name = role_name;
	}

	public List<Users> getUsers() {
		return users;
	}

	public void setUsers(List<Users> users) {
		this.users = users;
	}

}
