package mypackage.model;

public class ForgotPassword {
	public int user_id;
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	private String email_address;
	private String new_password;
	private String reenter_password;
	public ForgotPassword() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ForgotPassword(int user_id,String email_address, String new_password, String reenter_password) {
		super();
		this.user_id=user_id;
		this.email_address = email_address;
		this.new_password = new_password;
		this.reenter_password = reenter_password;
	}
	public String getEmail_address() {
		return email_address;
	}
	public void setEmail_address(String email_address) {
		this.email_address = email_address;
	}
	public String getNew_password() {
		return new_password;
	}
	public void setNew_password(String new_password) {
		this.new_password = new_password;
	}
	public String getReenter_password() {
		return reenter_password;
	}
	public void setReenter_password(String reenter_password) {
		this.reenter_password = reenter_password;
	}
}
