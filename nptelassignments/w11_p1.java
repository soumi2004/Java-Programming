package nptelassignments;

import java.util.Scanner;
import java.sql.*;
import static java.lang.System.*;

public class w11_p1 {
    public static void main(String args[]) {
        try {
            String DB_URL = "jdbc:sqlite:/tempfs/db";
            System.setProperty("org.sqlite.tmpdir", "/tempfs");

            // Open connection
            Connection conn = DriverManager.getConnection(DB_URL);
            out.print(conn.isValid(1));

            Scanner sc = new Scanner(System.in);
            int s = sc.nextInt();

            if (s == 1) {
                conn.close();
                out.print(conn.isValid(1)); // should print false
            }
            sc.close();
            conn.close();
        } catch (Exception e) {
            out.println(e);
        }
    }
}
