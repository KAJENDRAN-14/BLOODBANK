
package in.kce.wad.dao;

import java.sql.*;
import java.util.*;
import in.kce.wad.model.User;
import in.kce.wad.util.DBUtil;

public class UserDAO {

    public boolean register(User u) {

        String sql = "INSERT INTO bloodbank_users " +
            "(username,password,email,donor_name,blood_group,phone) " +
            "VALUES (?,?,?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getDonorName());
            ps.setString(5, u.getBloodGroup());
            ps.setString(6, u.getPhone());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean login(String username, String password) {

        String sql = "SELECT * FROM bloodbank_users " +
                     "WHERE username=? AND password=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<User> getAllUsers() {

        List<User> list = new ArrayList<>();

        String sql = "SELECT id, username, email, donor_name, " +
                     "blood_group, phone FROM bloodbank_users";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setDonorName(rs.getString("donor_name"));
                u.setBloodGroup(rs.getString("blood_group"));
                u.setPhone(rs.getString("phone"));

                list.add(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
