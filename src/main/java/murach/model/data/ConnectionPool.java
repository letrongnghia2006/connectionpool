package murach.model.data;

import javax.naming.InitialContext;
import javax.sql.*;
import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionPool {
    public static ConnectionPool pool = null;
    public static DataSource dataSource = null;

    public ConnectionPool() {
        try {
            InitialContext ic = new InitialContext();
            dataSource = (DataSource) ic.lookup("java:comp/env/jdbc/LapTrinhWeb");

        }catch (Exception e) {
            System.out.println(e);
        }
    }

    public static synchronized ConnectionPool getInstance() {
        if (pool == null) {
            pool = new ConnectionPool();
        }
        return pool;
    }


    public Connection getConnection() {
        try{
            return dataSource.getConnection();
        }catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }

    public void freeConnection (Connection c) {
        try {
            c.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
