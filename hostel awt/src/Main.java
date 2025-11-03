import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            System.out.println("Connection tested! isValid=" + con.isValid(2));
            
            // 👇 Add this line to open your Hostel Management window
            new HostelManagement();
        }
    }
}
