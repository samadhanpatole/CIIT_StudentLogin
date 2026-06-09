package mypackage.model;

public final class LoginModel {
	private String email_address;
	private String password;
	public LoginModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getEmail_address() {
		return email_address;
	}
	public void setEmail_address(String email_address) {
		this.email_address = email_address;
	}
	public LoginModel(String email_address, String password) {
		super();
		this.email_address = email_address;
		this.password = password;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

}
