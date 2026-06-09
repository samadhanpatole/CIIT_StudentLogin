package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import mypackage.model.*;
public interface UserRepository  extends JpaRepository<Users, Integer>{

	@Query(value="select user_id,user_name,gender,birth_date,email_address,mobile_number,city,r.role_id,role_name from tbluser u join tblrole r on u.role_id=r.role_id where email_address=:email_address and password=:password",nativeQuery = true)
	UserModel CheckUserLogin(@Param("email_address")String email,@Param("password")String password);
	@Query(value="select user_id,user_name,gender,birth_date,email_address,mobile_number,city,r.role_id,role_name from tbluser u join tblrole r on u.role_id=r.role_id where email_address=:email_address ",nativeQuery = true)
	UserModel getUserByEmailAddress(@Param("email_address")String email);
	
	@Query(value="select user_id,user_name,gender,birth_date,email_address,mobile_number,city,r.role_id,role_name from tbluser u join tblrole r on u.role_id=r.role_id where password=:password",nativeQuery = true)
	UserModel changepassword(@Param("password")String password);

}
