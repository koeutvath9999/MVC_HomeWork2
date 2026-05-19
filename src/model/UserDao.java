package model;

import utils.DataConnectionConfigure;
import utils.UserNotFoundException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

//repository or DAD - data access object
public class UserDao {
    //find All User
    public List<User> findAll(){
        String sql = "SELECT * FROM users";
        List<User> users = new ArrayList<>();
        try(Connection connection = DataConnectionConfigure.getConnection()){
            Statement statement = connection.createStatement();
            boolean isExecuted = statement.execute(sql);
            ResultSet resultSet = statement.getResultSet();
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String uuid = resultSet.getString("uuid");
                String username = resultSet.getString("user_name");
                String email = resultSet.getString("email");
                String password = resultSet.getString("password");
                String profile = resultSet.getString("profile");
                User user = new User(id,uuid,username,email,password,profile);
                //add user object to list
                users.add(user);
            }
        } catch (Exception exception) {
            System.out.println("Connection failed");
        }
        return users;
    }
    //remove User
    public int remove(User user) {

        String sql = "DELETE FROM users WHERE id=?";

        try (
                Connection connection = DataConnectionConfigure.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setInt(1, user.getId());

            int deletedRows = ps.executeUpdate();
            if (deletedRows == 0) {
                throw new UserNotFoundException(user.getUuid());
            }

            return deletedRows;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }


    //update User
//    public User update(User user) {
//        String sql = """
//            UPDATE users
//            SET user_name=?,
//                email=?,
//                password=?,
//                profile=?
//            WHERE uuid=?
//            """;
//        try(
//                Connection connection =
//                        DataConnectionConfigure.getConnection();
//                PreparedStatement ps =
//                        connection.prepareStatement(sql)
//        ){
//
//            ps.setString(1, user.getName());
//            ps.setString(2, user.getEmail());
//            ps.setString(3, user.getPassword());
//            ps.setString(4, user.getProfile());
//            ps.setString(5, user.getUuid());
//
//            int rows = ps.executeUpdate();
//
//            System.out.println("Updated rows: " + rows);
//
//        } catch (Exception e){
//            System.out.println(e.getMessage());
//        }
//
//        return user;
//    }

    public User update(User user) {
        String sql = """
        UPDATE users
        SET user_name=?,
            email=?,
            password=?,
            profile=?
        WHERE uuid=?
        """;
        try (
                Connection connection = DataConnectionConfigure.getConnection();
        ) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getProfile());

            // For PostgreSQL UUID
            ps.setString(5, user.getUuid());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Update successful");
            } else {
                System.out.println("No user found with UUID: " + user.getUuid());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }
    //save User
    public User save(User user) {
        String sql = """
            INSERT INTO users(uuid, user_name, email, password, profile)
            VALUES(?,?,?,?,?)
            """;
        try (Connection connection = DataConnectionConfigure.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, user.getUuid());
            preparedStatement.setString(2, user.getName());
            preparedStatement.setString(3, user.getEmail());
            preparedStatement.setString(4, user.getPassword());
            preparedStatement.setString(5, user.getProfile());

            int rowAffected = preparedStatement.executeUpdate();
            if (rowAffected <= 0) {
                throw new RuntimeException("Failed to insert new data into table users");
            }
            return user;
        } catch (Exception exception) {
            exception.printStackTrace(); // 👈 keep this to catch future errors
            throw new RuntimeException("Error during insert new user");
        }
    }
}
