package mypackage.services;

import org.apache.catalina.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import mypackage.repository.RolesRepository;
import mypackage.repository.UserRepository;
import mypackage.model.*;
import java.util.*;
@Service

public class UserRoleService {
	@Autowired
	UserRepository urepo;
	
	@Autowired
	RolesRepository rrepo;
	
	public Users Addusers( Users u ) {
		return urepo.save(u);
	}
	
	public List<Users> GetaAllUsers(){
		return urepo.findAll();
	}
	
	public List<Roles> Getroles() {
		 List<Roles> r=rrepo.findAll();
		 System.out.println(r.size());
		 return r;
	}
	public Roles getRole(int id) {
		return rrepo.findById(id).get();
	}
	public Users GetUser(int id) {
		Users u=urepo.findById(id).get();
		return u;
	}

	public UserModel CheckUserLogin(LoginModel l) {
		System.out.println(l.getEmail_address()+" "+l.getPassword());
		UserModel u=  urepo.CheckUserLogin(l.getEmail_address(), l.getPassword());
//		System.out.println(u.getUser_id()+" "+u.getUser_name());
		return u;
	}
	
	public UserModel GetUserByEmailAddress(String email) {
		UserModel u=urepo.getUserByEmailAddress(email);
		return u;
	}
	
	
	public void ChangePassword(ForgotPassword f) {
		Users u=urepo.findById(f.user_id).get();
		u.setPassword(f.getNew_password());
		urepo.save(u);
	}

	public UserModel newpassword(String password) {
		UserModel u=urepo.changepassword(password);
		return u;
	}
	public void updatePassword(int userId, String newPassword) {
	    Users u = urepo.findById(userId).orElse(null);
	    if (u != null) {
	        u.setPassword(newPassword);
	        urepo.save(u);
	    }
	}

}
