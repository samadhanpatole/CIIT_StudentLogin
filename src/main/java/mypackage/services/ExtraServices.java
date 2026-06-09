package mypackage.services;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import mypackage.model.EmailModel;

@Service
public class ExtraServices {

	 @Autowired
		JavaMailSender mailSender;
		 @Value("${spring.mail.username}")
		 public String user_name;
		 public void sendmail( EmailModel e) {
			 try {
			 MimeMessage message=mailSender.createMimeMessage();
			 message.setFrom(new InternetAddress(user_name));
			 message.setRecipients(MimeMessage.RecipientType.TO, e.getEmail_address());
			 message.setSubject(e.getSubject());
			 message.setContent(e.getMessage(),"text/html;charset=UTF-8");
			 mailSender.send(message);
			 }
			 catch(Exception ex) {
				 System.out.println("Exception"+ ex.getMessage());
				 
			 }
		 }
	public String genearteOTP(int size) {
		String data="0123456789";
		String otp="";
		Random r=new Random();
		for(int i=1;i<=size;i++) {
			int p=r.nextInt(0,data.length()-1);
			otp+=data.charAt(p);
		}
		return otp;
	}
	
	public String geneartePassword(int size) {
		String data="0123456789abcefghjiklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ@#$";
		String password="";
		Random r=new Random();
		for(int i=1;i<=size;i++) {
			int p=r.nextInt(0,data.length()-1);
			password+=data.charAt(p);
		}
		return password;
	}
	
}
