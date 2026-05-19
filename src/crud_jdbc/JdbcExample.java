package crud_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/RoadMap30Days";
		String user="root";
		String password="Kanth@7996";
		
		//JDB connection establishment
		try(Connection con=DriverManager.getConnection(url,user,password)){
			System.out.println("Connected to database successfully...");
			
			//create a statement
			Statement st=con.createStatement();
			
			//Execute a Query
			ResultSet res=st.executeQuery("select * from profile");
			
			//process results
			while(res.next()) {
				System.out.println("name: "+res.getString("name")+" email: "+res.getString("email"));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
	}

}
