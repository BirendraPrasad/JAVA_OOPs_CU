package JDBC;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class mysql_trail {
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/jdbc_trail",
                    "root",
                    "Birendra"
            );

            Statement st = con.createStatement();

            String sql = "INSERT INTO emp123 VALUES (102,'Biru')";


            int res = st.executeUpdate(sql);

            System.out.println(res + " record inserted successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}