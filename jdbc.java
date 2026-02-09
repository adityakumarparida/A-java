import java.sql.*;
public class jdbc {
    public static void main(String[] args) {

        String url = "jdbc:mysql://127.0.0.1:3306/forjdbc";
        String user = "root";
        String pass = "1234";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);


            PreparedStatement psInsert =
                    con.prepareStatement("INSERT INTO Learner VALUES (?,?,?,?)");
            psInsert.setInt(1, 3);
            psInsert.setString(2, "sunil");
            psInsert.setInt(3, 22);
            psInsert.setDouble(4, 30000);
            psInsert.executeUpdate();


            PreparedStatement psUpdate =
                    con.prepareStatement("UPDATE Learner SET salary=? WHERE ID=?");
            psUpdate.setDouble(1, 40000);
            psUpdate.setInt(2, 22);
            psUpdate.executeUpdate();


            PreparedStatement psSelect =
                    con.prepareStatement("SELECT * FROM Learner");
            ResultSet rs = psSelect.executeQuery();

            System.out.println("After Update:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " " +
                                rs.getString(2) + " " +
                                rs.getInt(3) + " " +
                                rs.getDouble(4)
                );
            }


            PreparedStatement psDelete =
                    con.prepareStatement("DELETE FROM Learner WHERE ID=?");
            psDelete.setInt(1, 3);
            psDelete.executeUpdate();

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}