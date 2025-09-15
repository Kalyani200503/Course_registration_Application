import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main1 {
	static int flag;
	public static Connection connect()
	{
		String url = "jdbc:mysql://localhost:3306/course_register_app";
		String username ="root";
		String password = "Kalyani@03";
		Connection con = null;
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url,username,password);
		}catch(Exception e){
			e.printStackTrace();
		}
		return con;
	}
	public static Scanner scan()
	{
		Scanner sc = new Scanner(System.in);
		return sc;
	}

	public static void main(String[] args) {
		Scanner sc = scan();
		int ch;
		System.out.println("Course Register Application");
		do {
		System.out.println("1.Register\n2.Login\n3.Exit");
		System.out.println("Enter any one option:");
		ch = sc.nextInt();
			if(ch==1)
			{
				register();
			}else if(ch==2)
			{
				login();
			}else {
				System.out.println("Thank you!!");
				System.exit(0);
			}
		}while(ch>=1 && ch<=2);
			
	}
	public static void register()
	{
	   Scanner sc = scan();
	   System.out.println("Enter your Id:");
	   String id = sc.next();
	   System.out.println("Enter your name:");
	   String name = sc.next();
	   System.out.println("Enter your Email Id:");
	   String email = sc.next();
	   System.out.println("Enter password:");
	   String password = sc.next();
	   System.out.println("Enter your address:");
	   String address = sc.next();
	   System.out.println("Enter your profession:");
	   String profession = sc.next();
	   try {
		       Connection con = connect();
		       String query = "insert into user(id,name,email,password,address,profession) values(?,?,?,?,?,?);";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1, id);
		       ps.setString(2,name);
		       ps.setString(3,email);
		       ps.setString(4,password);
		       ps.setString(5,address);
		       ps.setString(6, profession);
		       flag = ps.executeUpdate();
	           System.out.println("You have Registered Successfully!!");
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
	}
	public static void login()
	{
		   Scanner sc = scan();
		   System.out.println("Enter your Email Id:");
		   String email = sc.next();
		   System.out.println("Enter password:");
		   String password = sc.next();
		   if(email.equals("admin@gmail.com") && password.equals("Admin@123")) {
			   admin();
		   }else  {
			   user(email,password);
		   }
	}
	public static void admin(){
		Scanner sc = scan();
		int op;
    	do 
    	{
    		System.out.println("1.register course   2.view course   3.view students   4.view professors   5.delete course   6.delete students   7.delete professors   8.Return to main menu");
            System.out.println("Enter one option:");
    		op = sc.nextInt();
    		switch(op) {
    		case 1:registercourse();break;
    		case 2:viewcourses();break;
    		case 3:viewstudents();break;
    		case 4:viewprofessors();break;
    		case 5:deletecourse();break;
    		case 6:deletestudents();break;
    		case 7:deleteprofessors();break;
    		}
    	}while(op>=1 && op<=7);
	}
    public static void user(String email,String password)
    {
		   try {
			   Connection con = connect();
			   String query = "select 1 from user where email = ?;"; 
			   PreparedStatement ps = con.prepareStatement(query);
			   ps.setString(1, email);
			   ResultSet rs = ps.executeQuery();
			   if(rs.next())
			   {
				   String query1 = "select 1 from user where password = ?;"; 
				   PreparedStatement pst = con.prepareStatement(query1);
				   pst.setString(1, password);
				   ResultSet r = pst.executeQuery();
				   if(r.next()) {
					   users(email);
				   }else{
					   System.out.println("Your password is Incorrect!!");
					   changepassword(email);
				   }
				   pst.close();
			   }else{
				   System.out.println("Please Register!!!");
			   }
			   con.close();
			   ps.close();
		   }catch(Exception e) {
			   e.printStackTrace();
		   }
		     
	}
    public static void users(String email)
    {
    	try {
    		   Connection con = connect();
    		   String query1 = "select profession from user where email = ?;"; 
			   PreparedStatement ps = con.prepareStatement(query1);
			   ps.setString(1, email);
			   ResultSet r = ps.executeQuery();
			   if(r.next()) {
				   String s = r.getString("profession");
				   if(s.equals("student"))
				   {
					   student(email);
				   }else {
					   professor(email);
				   }
			   }
			   con.close();
			   ps.close();
    	}catch(Exception e){
    		e.printStackTrace();
    	}
    
    }
    public static void student(String email)
    {
    	Scanner sc = scan();
    	int op;
        	do 
        	{
        		System.out.println("1.Enroll for the course   2.View Courses   3.View Enrolled courses   4.Change password   5.View Scores   6.View Total report card   7.Return to main menu");
                System.out.println("Enter one option:");
        		op = sc.nextInt();
        		switch(op) {
        		case 1:enroll();break;
        		case 2:viewcourses();break;
        		case 3:viewenrolledcourses(email);break;
        		case 4:changepassword(email);break;
        		case 5:viewscores(email);break;
        		case 6:viewreport(email);
        		}
        	}while(op>=1 && op<=6);
    }
    public static void professor(String email)
    {
    	Scanner sc = scan();
    	int op;
    	do 
    	{
    		System.out.println("1.Enroll to handle course   2.View Courses   3.View Courses handled   4.Return to main menu");
            System.out.println("Enter one option:");
    		op = sc.nextInt();
    		switch(op) {
    		case 1:handle();break;
    		case 2:viewcourses();break;
    		case 3:viewcourseshandled(email);break;
    		}
    	}while(op>=1 && op<=3);
    }
    public static void changepassword(String email)
    {
    	   Scanner sc = scan();
    	   System.out.println("Enter New Password:");
		   String newpassword = sc.next();
		   try {
			   Connection con = connect();
			   String query2 = "update user set password = ? where email = ?;"; 
			   PreparedStatement psmt = con.prepareStatement(query2);
			   psmt.setString(1, newpassword);
			   psmt.setString(2,email);
			   flag = psmt.executeUpdate();
			   System.out.println("Your Password Updated Successfully!!!");
			   con.close();
			   psmt.close();
		   }catch(Exception e) {
			   e.printStackTrace();
		   }	   
    }
    public static void registercourse()
    {
       Scanner sc = scan();
       System.out.println("Enter Course Id:");
  	   int cid = sc.nextInt();
  	   System.out.println("Enter Course name:");
  	   String cname = sc.next();
  	   System.out.println("Enter Course Duration:");
  	   String duration = sc.next();
  	   System.out.println("Enter Course Price:");
  	   int price = sc.nextInt();
  	   try {
  		       Connection con = connect();
  		       String query = "insert into course(cid,cname,duration,price) values(?,?,?,?);";
  		       PreparedStatement ps = con.prepareStatement(query);
  		       ps.setInt(1, cid);
  		       ps.setString(2,cname);
  		       ps.setString(3,duration);
  		       ps.setInt(4,price);
  		       flag = ps.executeUpdate();
  	           System.out.println("You have Registered the Course Successfully!!");
  	           con.close();
  	           ps.close();
  	   }catch(Exception e) {
  		   e.printStackTrace();
  	   }
    }
    public static void viewcourses()
    {
    	try {
		       Connection con = connect();
		       String query = "select * from  course;";
		       PreparedStatement ps = con.prepareStatement(query);
		       ResultSet rs = ps.executeQuery();
	           System.out.println("CourseId     CourseName    Duration   Price");
	           while(rs.next())
	           {
	        	   System.out.println("    "+rs.getInt("cid")+"        "+rs.getString("cname")+"         "+rs.getString("duration")+"     "+rs.getInt("price"));
	           }
	           System.out.println();
	           rs.close();
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
    }
    public static void viewstudents()
    {
    	try {
		       Connection con = connect();
		       String query = "select * from user where profession = ?;";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1,"student");
		       ResultSet rs = ps.executeQuery();
	           System.out.println("StudentId     StudentName     Email                  Password         Address");
	           while(rs.next())
	           {
	        	   System.out.println("    "+rs.getString("id")+"        "+rs.getString("name")+"         "+rs.getString("email")+"     "+rs.getString("password")+"   "+rs.getString("address"));
	           }
	           System.out.println();
	           rs.close();
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
    }
    public static void viewprofessors()
    {
    	try {
		       Connection con = connect();
		       String query = "select * from user where profession = ?;";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1,"professor");
		       ResultSet rs = ps.executeQuery();
	           System.out.println("ProfessorId     ProfessorName     Email                  Password            Address");
	           while(rs.next())
	           {
	        	   System.out.println("    "+rs.getString("id")+"        "+rs.getString("name")+"         "+rs.getString("email")+"     "+rs.getString("password")+"   "+rs.getString("address"));
	           }
	           System.out.println();
	           rs.close();
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
    }
    public static void deletecourse()
    {
    	Scanner sc = scan();
    	System.out.println("Enter CourseId Which You Want To Delete:");
    	int id = sc.nextInt();
    	 try {
		       Connection con = connect();
		       String query = "delete from course where cid = ?;";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setInt(1, id);
		       flag = ps.executeUpdate();
	           System.out.println("You have Successfully Deleted the Course!!");
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }  	
    }
    public static void deletestudents()
    {
    	Scanner sc = scan();
    	System.out.println("Enter StudentId Which You Want To Delete:");
    	String id = sc.next();
    	 try {
		       Connection con = connect();
		       String query = "delete from user where id = ? and profession = ?;";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1, id);
		       ps.setString(2, "student");
		       flag = ps.executeUpdate();
	           System.out.println("You have Deleted Successfully!!");
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }  	
    }
    public static void deleteprofessors()
    {
    	Scanner sc = scan();
    	System.out.println("Enter ProfessorId Which You Want To Delete:");
    	String id = sc.next();
    	 try {
		       Connection con = connect();
		       String query = "delete from user where id = ? and profession = ?;";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1, id);
		       ps.setString(2, "professor");
		       flag = ps.executeUpdate();
	           System.out.println("You have Deleted Successfully!!");
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   } 
    }
    public static void enroll()
    {
    	Scanner sc = scan();
    	System.out.println("Enter StudentId:");
    	String id = sc.next();
    	System.out.println("Enter CourseId:");
        int cid = sc.nextInt();
        System.out.println("Enter Score:");
    	int score = sc.nextInt();
    	 try {
		       Connection con = connect();
		       String query = "insert into enroll(id,cid,score) values(?,?,?);";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1, id);
		       ps.setInt(2,cid);
		       ps.setInt(3, score);
		       flag = ps.executeUpdate();
	           System.out.println("You have Enrolled the Course Successfully!!");
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
    }
    public static void viewreport(String email)
    {
    	String s="";
    	try {
		       Connection con = connect();
		       String query = "select name from user where email = ?";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1, email);
		       ResultSet rs = ps.executeQuery();
	           if(rs.next())
	           {
	        	   s = rs.getString("name");
	           }
	           String query1 = "select c.cname,e.score from  course as c inner join enroll as e on c.cid = e.cid where e.id = (select id from user where email = ?);";
		       PreparedStatement ps1 = con.prepareStatement(query1);
		       ps1.setString(1, email);
		       ResultSet r = ps1.executeQuery();
		       System.out.println("                    Report Card");
		       System.out.println("Name: "+s);
		       System.out.println("Email: "+email);
		       System.out.println("\nCourseName        Grade");
	           while(r.next())
	           {
	        	   System.out.println("  "+r.getString("cname")+"             "+grade(r.getInt("score")));
	           }
	           System.out.println();
	           rs.close();
	           con.close();
	           ps.close();
	           ps1.close();
	           r.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
    }
    public static void viewenrolledcourses(String email)
    {
    	try {
		       Connection con = connect();
		       String query = "select cid,cname from  course where cid in (select cid from enroll where id = (select id from user where email = ?));";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1, email);
		       ResultSet rs = ps.executeQuery();
	           System.out.println("CourseId     CourseName");
	           while(rs.next())
	           {
	        	   System.out.println("    "+rs.getInt("cid")+"         "+rs.getString("cname"));
	           }
	           System.out.println();
	           rs.close();
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
    }
    public static void viewscores(String email)
    {
    	try {
		       Connection con = connect();
		       String query = "select c.cname,e.score from  course as c inner join enroll as e on c.cid = e.cid where e.id = (select id from user where email = ?);";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1, email);
		       ResultSet rs = ps.executeQuery();
	           System.out.println("CourseName      Score");
	           while(rs.next())
	           {
	        	   System.out.println("    "+rs.getString("cname")+"      "+rs.getInt("score"));
	           }
	           System.out.println();
	           rs.close();
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
    }
    public static void handle()
    {
    	Scanner sc = scan();
    	System.out.println("Enter ProfessorId:");
    	String id = sc.next();
    	System.out.println("Enter CourseId:");
    	int cid = sc.nextInt();
    	 try {
		       Connection con = connect();
		       String query = "insert into handle(id,cid) values(?,?);";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1,id);
		       ps.setInt(2, cid);
		       flag = ps.executeUpdate();
	           System.out.println("You have Successfully Enrolled to Handle the Course!!");
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
    }
    public static void viewcourseshandled(String email)
    {
    	try {
		       Connection con = connect();
		       String query = "select cid,cname from  course where cid in (select cid from handle where id = (select id from user where email = ?));";
		       PreparedStatement ps = con.prepareStatement(query);
		       ps.setString(1, email);
		       ResultSet rs = ps.executeQuery();
	           System.out.println("CourseId     CourseName");
	           while(rs.next())
	           {
	        	   System.out.println("    "+rs.getInt("cid")+"         "+rs.getString("cname"));
	           }
	           System.out.println();
	           rs.close();
	           con.close();
	           ps.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
    }
    public static char grade(int score)
    {
    	if(score>=90 && score<=100)
    	  return 'S';
    	else if(score>=80 && score<=89)
    	  return 'A';
    	else if(score>=70 && score<=79)
    	  return 'B';
    	else if(score>=60 && score<=69)
    	  return 'C';
    	else if(score>=50 && score<=59)
    	  return 'D';
    	else if(score>=40 && score<=49)
    	  return 'E';
    	else
    	  return 'F';
    }
}