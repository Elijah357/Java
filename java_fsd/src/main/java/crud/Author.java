package crud;
import java.sql.*;

public class Author {

        public void statement() throws ClassNotFoundException, SQLException {
            String str = "select * from storeauthor where id = 1;";
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/crud?autoReconnect=true&useSSL=false", "root", "Elite55<i>");
                 Statement stmt  = con.createStatement();
            ) {
                ResultSet rs = stmt.executeQuery(str);
                while (rs.next()) {
                    String id = rs.getString("id");
                    String name = rs.getString("name");
                    String city = rs.getString("city");
                    System.out.println(id);
                    System.out.println(name);
                    System.out.println(city);

                }
            }
        }

        public void insert() throws ClassNotFoundException, SQLException {
            String str = "insert into storeauthor values(3, 'Eli', 'Lagos')";
            Class.forName("com.mysql.cj.jdbc.Driver");

             try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/crud?autoReconnect=true&useSSL=false", "root", "Elite55<i>");
              Statement stmt  = con.createStatement();
         ) {
            int affectedRows = stmt.executeUpdate(str);
            System.out.println(affectedRows);
         }
        }

        public static void main(String[] args) {
            Author author = new Author();
            try {
                //author.statement();
                author.insert();
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

