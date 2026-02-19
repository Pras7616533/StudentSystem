package database;

import java.sql.Connection;
import java.sql.DriverManager;

import io.github.cdimascio.dotenv.Dotenv;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            // Load .env file
            Dotenv dotenv = Dotenv.load();

            String host = dotenv.get("DB_HOST");
            String port = dotenv.get("DB_PORT");
            String db   = dotenv.get("DB_NAME");
            String user = dotenv.get("DB_USER");
            String pass = dotenv.get("DB_PASS");

            String url = "jdbc:mysql://" + host + ":" + port + "/" + db;

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, user, pass);

            System.out.println("Database Connected using .env!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
