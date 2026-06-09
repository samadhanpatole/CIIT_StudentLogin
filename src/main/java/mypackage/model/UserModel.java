package mypackage.model;

public class UserModel {

	private int user_id;
	private String user_name;
	private String gender;
	private String birth_date;
	private String email_address;
	private String mobile_number;
	private String city;
	private int role_id;
	private String role_name;

	public UserModel(int user_id, String user_name, String gender, String birth_date, String email_address,
			String mobile_number, String city, int role_id, String role_name) {
		super();
		this.user_id = user_id;
		this.user_name = user_name;
		this.gender = gender;
		this.birth_date = birth_date;
		this.email_address = email_address;
		this.mobile_number = mobile_number;
		this.city = city;

		this.role_id = role_id;
		this.role_name = role_name;
	}

	public UserModel(String user_name, String gender, String birth_date, String email_address, String mobile_number,
			String city,  int role_id, String role_name) {
		super();
		this.user_name = user_name;
		this.gender = gender;
		this.birth_date = birth_date;
		this.email_address = email_address;
		this.mobile_number = mobile_number;
		this.city = city;

		this.role_id = role_id;
		this.role_name = role_name;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}

	public String getRole_name() {
		return role_name;
	}
	public void setRole_name(String role_name) {
		this.role_name = role_name;
	}
	public UserModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public UserModel(String user_name, String gender, String birth_date, String email_address, String mobile_number,
			String city,   int role_id) {
		super();
		this.user_name = user_name;
		this.gender = gender;
		this.birth_date = birth_date;
		this.email_address = email_address;
		this.mobile_number = mobile_number;
		this.city = city;

		this.role_id = role_id;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getBirth_date() {
		return birth_date;
	}
	public void setBirth_date(String birth_date) {
		this.birth_date = birth_date;
	}
	public String getEmail_address() {
		return email_address;
	}
	public void setEmail_address(String email_address) {
		this.email_address = email_address;
	}
	public String getMobile_number() {
		return mobile_number;
	}
	public void setMobile_number(String mobile_number) {
		this.mobile_number = mobile_number;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}

	public int getRole_id() {
		return role_id;
	}
	public void setRole_id(int role_id) {
		this.role_id = role_id;
	}
	
}
