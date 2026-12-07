package com.cts;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.cts.models.*;

public class JavaUtil {
    public Connection getConnection() {
        String dbUrl = "jdbc:mysql://localhost:3306/cognizant?useSSL=false";
        String dbUser = "root";
        String dbPassword = "YIeI5lk3IWywN8PnnDoF";

        Connection conn = null;
        try {
            conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
            if (conn != null) {
                return conn;
            } else {
                System.out.println("Incorrect Credentials");
            }
        } catch (SQLException e ){
            e.printStackTrace();
        }

        return conn;
    }

    public List<UserDTO> getAllUsers() {
        final String sql = "SELECT id, firstname, lastname, email FROM users;";

        List<UserDTO> users = new ArrayList<>();

        try (Connection conn = getConnection();
                Statement statement = conn.createStatement()) {
            ResultSet res = statement.executeQuery(sql);
            
            while(res.next()) {
                User user = mapRow(res);
                UserDTO udto = toDTO(user);
                users.add(udto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }

    public UserDTO getUserById(long id) {
        final String sql = "SELECT id, email, firstname, lastname FROM users WHERE id = ?";

        try (
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setLong(1, id);

            try (ResultSet res = ps.executeQuery()) {
                if (res.next()) {
                    User user = mapRow(res);
                    UserDTO udto = toDTO(user);
                    return udto;
                }
            } catch( SQLException e) {
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void updateRecord(UserDTO udto) {
        String sql = "UPDATE users SET firstname=?, lastname=?, email=? WHERE id=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, udto.getFirstname());
            ps.setString(2, udto.getLastname());
            ps.setString(3, udto.getEmail());
            ps.setLong(4, udto.getId());

            int i = ps.executeUpdate();
            System.out.println(i);
       
        } catch (SQLException e ){
            e.printStackTrace();
        }
    }

    public void deleteRecord(UserDTO dto) {
        final String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, dto.getId());
            
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertUser(UserDTO dto) {
        final String sql = "INSERT INTO users VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, dto.getId());
            ps.setString(2, dto.getFirstname());
            ps.setString(3, dto.getLastname());
            ps.setString(4, dto.getEmail());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int addNumber(int num1, int num2) {
        String sql = "{? = call add_numbers(?, ?)}";
        
        

        try (Connection conn = getConnection();
            CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.registerOutParameter(1, Types.INTEGER);
            stmt.setInt(2, num1);
            stmt.setInt(3, num2);
            stmt.execute();

            int result = stmt.getInt(1);

            return result;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    public void printMetaData() {
        final String sql = "SELECT id, email, firstname, lastname FROM users WHERE id = 1";

        try (
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            try (ResultSet res = ps.executeQuery()) {
                ResultSetMetaData meta = res.getMetaData();
                int n = meta.getColumnCount();
                for(int i = 1; i <= n; i++) {
                    System.out.println("Column label: " + meta.getColumnLabel(i));
                    System.out.println("Column Name: " + meta.getColumnName(i));
                    System.out.println("Column Type: " + meta.getColumnTypeName(i));
                }
            } catch( SQLException e) {
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Converts the current ResultSet row into a User ENTITY (DB row -> entity)
	private User mapRow(ResultSet result) throws SQLException {
		User user = new User();
		user.setId(result.getLong("id"));
		user.setEmail(result.getString("email"));
		user.setFirstname(result.getString("firstname"));
		user.setLastname(result.getString("lastname"));
		return user;
	}

	// Entity -> DTO : used when sending data OUT of the DAO to callers
	private UserDTO toDTO(User user) {
		if (user == null) return null;
		return new UserDTO(user.getId(), user.getFirstname(), user.getLastname(), user.getEmail());
	}

	// DTO -> Entity : used when data comes IN from callers to be saved
	private User toEntity(UserDTO dto) {
		if (dto == null) return null;
		return new User(dto.getId(), dto.getFirstname(), dto.getLastname(), dto.getEmail());
	}
}
