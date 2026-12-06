import java.sql.*;
import com.tour.dto.HotelDto;

public class HotelDao {
    private static final String URL = System.getenv("TOURISM_DB_URL");
    private static final String USER = System.getenv("TOURISM_DB_USER");
    private static final String PASSWORD = System.getenv("TOURISM_DB_PASSWORD");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public int addHotel(HotelDto hotel) throws SQLException {
        String sql = "INSERT INTO AddHotel (HotelName, Tplace) VALUES (?, ?)";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, hotel.getHotelName());
            statement.setString(2, hotel.getTplace());
            return statement.executeUpdate();
        }
    }

    public int updateHotel(HotelDto hotel) throws SQLException {
        String sql = "UPDATE UpdHotel SET HotelName=?, Tplace=? WHERE HotelID=?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, hotel.getHotelName());
            statement.setString(2, hotel.getTplace());
            statement.setInt(3, hotel.getHotelId());
            return statement.executeUpdate();
        }
    }

    public int deleteHotel(int hotelId) throws SQLException {
        String sql = "DELETE FROM DelHotel WHERE HotelID=?";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, hotelId);
            return statement.executeUpdate();
        }
    }
}
