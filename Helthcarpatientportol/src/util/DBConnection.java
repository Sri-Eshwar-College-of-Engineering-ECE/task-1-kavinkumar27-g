package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

public static Connection getConnection(){

Connection con=null;

try {

// MYSQL DRIVER LOAD
Class.forName("com.mysql.cj.jdbc.Driver");

// DATABASE CONNECTION
con=DriverManager.getConnection(
"jdbc:mysql://localhost:3306/healthcare",
"root",
"root");

System.out.println("Database Connected");

}
catch(Exception e){
e.printStackTrace();
}

return con;
}
}
