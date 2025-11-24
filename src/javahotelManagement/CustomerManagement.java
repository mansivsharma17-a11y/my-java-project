package javahotelManagement;

import java.sql.*;

public class CustomerManagement {
	Connection con;
	@SuppressWarnings("resource")
	
	
	void insertData()  throws ClassNotFoundException, SQLException{
		Class.forName("com.mysql.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelManagement","root","root");

		String insertquery ="insert into customer values(?,?,?,?)";
		PreparedStatement ps = con.prepareStatement(insertquery);

		java.util.Scanner sc=new java.util.Scanner(System.in);
		
		System.out.print("Enter customer name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter Phone Number: ");
		String phone = sc.nextLine();
		
		System.out.print("Enter room id: ");
		int room_id= sc.nextInt();
		
		System.out.print("Enter customer id: ");
		int customer_id=sc.nextInt();
		

		
		ps.setInt(1, customer_id);
		ps.setString(2, name);
        ps.setString(3, phone);
        ps.setInt(4, room_id);
        ps.executeUpdate();//use execteUpdate for insert/update/delete
        System.out.println("Data inserted successfully!");
        
        con.close();
        
	}
	
	void selectdata() {
		System.out.println("Inside Update Method");
		
	}
	void deletedata() {
		System.out.println("Inside Delete Method");
	}
	
}

