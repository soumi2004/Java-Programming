package nptelassignments;

import java.sql.*; // All sql classes are imported
import java.util.Scanner; // Semicolon is added

public class w11_p3 {
    public static void main(String args[]) {
        try {
            Connection conn = null;
            String DB_URL = "jdbc:sqlite:/tempfs/db";
            System.setProperty("org.sqlite.tmpdir", "/tempfs");
            // Connection object is created
            conn = DriverManager.getConnection(DB_URL);
            conn.close(); // variable is fixed
            System.out.print(conn.isClosed());
            Scanner sc = new Scanner(System.in);
            int s = sc.nextInt();
            if (s == 6) {
                System.out.print(false);
            }
            sc.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
