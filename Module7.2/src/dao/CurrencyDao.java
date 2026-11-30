package dao;

import datasource.MariaDbConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CurrencyDao {

    public double getExchangeRate(String abbreviation) throws SQLException {
        String sql = "SELECT conversion_rate FROM currencies WHERE abbreviation = ?";
        try (Connection conn = MariaDbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, abbreviation);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("conversion_rate");
            }
        }
        throw new SQLException("Currency not found: " + abbreviation);
    }
}