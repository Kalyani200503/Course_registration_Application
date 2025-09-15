
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Create1 {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/course_register_app";
		String username ="root";
		String password = "Kalyani@03";
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(url,username,password);
			Statement stmt1 = con.createStatement();
			String query1 = "create table user1(id varchar(10) primary key,name varchar(50),email varchar(100)unique,password varchar(20) unique,address varchar(30),profession varchar(10));";
			System.out.println("Successfull "+stmt1.execute(query1));
			Statement stmt2 = con.createStatement();
			String query2 = "create table course1(cid int primary key,cname varchar(50),duration varchar(10),price int);";
			System.out.println("Successfull "+stmt2.execute(query2));
    		Statement stmt3 = con.createStatement();
			String query3 = "create table enroll1(id varchar(10),cid int,score int);";
			System.out.println("Successfull "+stmt3.execute(query3));
		}catch(Exception e){
			e.printStackTrace();
		}

	}

}
