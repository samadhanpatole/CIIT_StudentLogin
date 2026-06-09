package mypackage.controller;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;


import mypackage.model.*;
import mypackage.services.*;

@Controller
public class UserController	 {
	
	@Autowired
	UserRoleService service;
	@Autowired
	ExtraServices eservice;
	
	@GetMapping("/")
	public String Getprofile(Model m,HttpSession session) {
		
		
		return "Dashboard";
	}
	
	@GetMapping("/login")
	public String Login( Model m) {
		LoginModel lm=new LoginModel();
		m.addAttribute("loginform",lm);
		return "Login";
	}
	@PostMapping("/login")
	public String Login(@ModelAttribute("model")LoginModel l,HttpSession session, Model m) {
		
		UserModel um=service.CheckUserLogin(l);
		if(um!=null) {
			session.setAttribute("user", um);
			return "Home";
		}
		else {
			m.addAttribute("msg","Invalid email address or password");
			LoginModel lm=new LoginModel();
			m.addAttribute("loginform",lm);
			m.addAttribute("msg","invalid email address or password");
			return "Login";
			
		}
	}
	
	@GetMapping("/register")
	public String Registration( Model m) {
		UserModel u= new UserModel();
		m.addAttribute("user",u);
		List<Roles> roles=service.Getroles();
		m.addAttribute("roles",roles);
		return "Register";
	}
	
	
	@PostMapping("/register")
	public String Adduser(@ModelAttribute("user") UserModel u,HttpSession session,Model m) {
		session.setAttribute("user", u);
		String otp=eservice.genearteOTP(4);
		session.setAttribute("otp", otp);
		String msg="<h3> Dear"+u.getUser_name()+",</h3><p> Your email verification otp is</p><h4>"+otp+"<h4>";
		EmailModel em=new EmailModel(u.getUser_name(),u.getEmail_address(),"Email Verification OTP",msg);
		eservice.sendmail(em);
		return "redirect:verify";
		
	}
	@GetMapping("/verify")
	public String Verification(HttpSession session,Model m) {
		OtpModel p=new OtpModel();
		m.addAttribute("form",p);
		m.addAttribute("msg","");
		m.addAttribute("");

		return "OTPVerify";
	}
	
	@PostMapping("/verify")
	public String SubmitVerification(@ModelAttribute("otpmodel") OtpModel op,HttpSession session,Model m) {
	
		String userotp=op.getUser_otp();
		String sessionotp=session.getAttribute("otp").toString();
		if(userotp.equals(sessionotp)) {
			UserModel u=(UserModel)session.getAttribute("user");
			String password=eservice.geneartePassword(10);
			Roles r=service.getRole(u.getRole_id());
			Users user=new Users(0, u.getUser_name(), u.getGender(), u.getBirth_date(), u.getEmail_address(),u.getMobile_number(), u.getCity(),password, r);
			service.Addusers(user);
			m.addAttribute("msg","User registered successfully");
			String msg="<h3> Dear"+u.getUser_name()+",</h3><p> Your email verification completed sucessfully </p><p>You can login your account by using following crendetials </p><p>Email Address= <b>"+u.getEmail_address()+"</b> <br/> Password= <b>"+password+"</b> </p><h4></h4>";
			EmailModel em=new EmailModel(u.getUser_name(),u.getEmail_address(),"Email Verification ",msg);
			eservice.sendmail(em);
			return "redirect:login";
		}
		else {
			m.addAttribute("errormsg","Invalid otp");
			OtpModel p=new OtpModel();
			m.addAttribute("form",p);
			return "OTPVerify";

		}
	}
	
	@GetMapping("/profile")
	public String ProfileView(Model m,HttpSession session) {
		if(session.getAttribute("user")!=null) {
			UserModel u=(UserModel)session.getAttribute("user");
			m.addAttribute("u",u);
			return "Profile";
		
	}
		else {
			return "redirect:login";
		}
		
		
	}

	
	@GetMapping("/home")
	public String homepage(Model m,HttpSession session) {
		if(session.getAttribute("user")!=null) {
			UserModel u=(UserModel)session.getAttribute("user");
			m.addAttribute("user",u);
			
		}
		return "Home";
		
	}
	
	@GetMapping("/changepassword")
	public String changePasswordPage(Model m) {
	    m.addAttribute("password", new Changepassword());
	    return "ChangePassword";
	}

	@PostMapping("/changepassword")
	public String changePasswordSubmit( @ModelAttribute("password") Changepassword ch,HttpSession session,Model m) {

	    UserModel user = (UserModel) session.getAttribute("user");

	    if (user == null) {
	        return "redirect:/login";
	    }

	    Users dbUser = service.GetUser(user.getUser_id());

	 
	    if (!dbUser.getPassword().equals(ch.getCurrent_password())) {
	        m.addAttribute("errormsg", "Current password is incorrect");
	        return "ChangePassword";
	    }

	    
	    if (!ch.getNew_password().equals(ch.getConfirm_password())) {
	        m.addAttribute("errormsg", "New password and confirm password do not match");
	        return "ChangePassword";
	    }

	    
	    dbUser.setPassword(ch.getNew_password());
	    service.Addusers(dbUser);

	    m.addAttribute("msg", "Password changed successfully.");

	    return "ChangePassword";
	}


	@GetMapping("/logout")
	public String logout( HttpSession session) {
		session.removeAttribute("user");
		
		return "redirect:/login";
	}
	
	
	@GetMapping("/forgotpassword")
	public String forgotpassword(Model m) {
		ForgotPassword f=new ForgotPassword();
		m.addAttribute("passwordmodel",f);
		return "ForgotPassword";
	}
	@PostMapping("/forgotpassword")
	public String forgotpassword(@ModelAttribute("p")ForgotPassword fmodel, Model m) {

		UserModel u=service.GetUserByEmailAddress(fmodel.getEmail_address());
		if(u!=null) {
			String link="<a href='http://localhost:1111/generatenewpassword?id="+u.getUser_id()+"' target='_blank'>Click here to generate new password</a>";
			String message="<h2>Dear "+u.getUser_name()+",</h2><p>Your new password generation link is as follow.</p><p>"+link+"</p>";
		EmailModel em=new EmailModel(u.getUser_name(), u.getEmail_address(), "New Password Generation Link", message);
		eservice.sendmail(em);
		m.addAttribute("msg","new password generation link is sent on your registered email address");			

		}
		else {
			m.addAttribute("errormsg","Invalid email address");
		}
		ForgotPassword f=new ForgotPassword();
		m.addAttribute("passwordmodel",f);
		return "ForgotPassword";
	}

	@GetMapping("/generatenewpassword")
	public String generatenewpassword(@RequestParam("id") int id, Model m) {
		System.out.println(id);
		Users u=service.GetUser(id);
		ForgotPassword f=new ForgotPassword(id, u.getEmail_address(), null, null);
		m.addAttribute("passwordmodel",f);
		return "GenerateNewPassword";
	}
	
	@PostMapping("/generatenewpassword")
	public String Submitnewpassword(@ModelAttribute("d")ForgotPassword f, Model m) {

		if(!f.getNew_password().equals(f.getReenter_password())) {
			m.addAttribute("errormsg","new password & confirm password are not matched");
		}
		else {
			service.ChangePassword(f);
			m.addAttribute("msg","New password generated successfully");
		}
		Users u=service.GetUser(f.getUser_id());
		ForgotPassword fr=new ForgotPassword(f.getUser_id(), u.getEmail_address(), null, null);
		m.addAttribute("passwordmodel",fr);
		return "redirect:login";
	}

}
