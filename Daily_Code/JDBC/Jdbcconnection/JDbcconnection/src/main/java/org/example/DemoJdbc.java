
package org.example;
import java.sql.*;

public class DemoJdbc {
    public static void main(String []s) throws ClassNotFoundException, SQLException {
        String url="jdbc:postgresql://localhost:5432/demo";
        String uname="postgres";
        String pass="8888";
        String query="update student set sname='Max' where sid=5";
        //Class.forName("org.postgresql.Driver");
        Connection con= DriverManager.getConnection(url,uname,pass);
        System.out.println("Connesction Established");
        Statement st=con.createStatement();
       boolean status= st.execute(query);
       System.out.println(status);
//        ResultSet rs=st.executeQuery(query);
       //System.out.println(rs.next());
//        rs.next();
//        String name = rs.getString("sname");
//        System.out.println("Name of student " + name);
//        while(rs.next()){
//            System.out.print(rs.getInt(1) + " - ");
//            System.out.print(rs.getInt(2) + " - ");
//            System.out.print(rs.getString(3));
//            System.out.println();      }
        con.close();
        System.out.println("connection closed");


    }

}
