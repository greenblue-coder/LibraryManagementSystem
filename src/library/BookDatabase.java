package library;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDatabase {
    private String DRIVER = "com.mysql.cj.jdbc.Driver";
    private String HOST = "localhost";
    private int PORT = 3306;
    private String USER = "root";
    private String PASS = "tatotunturi_1919";
    private String DB = "LBMS";
    private String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB;

    public boolean save(Book book) {
        String strSql = "INSERT INTO tbl_books VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstat = conn.prepareStatement(strSql)) {
            
            pstat.setInt(1, book.getBid());
            pstat.setString(2, book.getTitle());
            pstat.setString(3, book.getAuthor());
            pstat.setString(4, book.getCategory());
            pstat.setString(5, book.getStatus());
            pstat.setString(6, book.getIsbn());
            pstat.setString(7, book.getPurchaseDate());
            pstat.setString(8, book.getShelfLocation());
            
            pstat.executeUpdate();
            return true;
        } catch (Exception e) {
            System.err.println("Error : " + e.getMessage());
            return false;
        }
    }

    public Book search(int bid) {
        String strSql = "SELECT * FROM tbl_books WHERE bid=?";
        Book book = null;
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstat = conn.prepareStatement(strSql)) {
            
            pstat.setInt(1, bid);
            ResultSet rs = pstat.executeQuery();
            if (rs.next()) {
                book = new Book();
                book.setBid(bid);
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setCategory(rs.getString("category"));
                book.setStatus(rs.getString("status"));
                book.setIsbn(rs.getString("isbn"));
                book.setPurchaseDate(rs.getString("purchase_date"));
                book.setShelfLocation(rs.getString("shelf_location"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return book;
    }

    public List<Book> all() {
        List<Book> books = new ArrayList<>();
        String strSql = "SELECT * FROM tbl_books";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             ResultSet rs = conn.createStatement().executeQuery(strSql)) {
            
            while (rs.next()) {
                Book b = new Book();
                b.setBid(rs.getInt("bid"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setStatus(rs.getString("status"));
                books.add(b);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return books;
    }

    public boolean delete(int bid) {
        String sql = "DELETE FROM tbl_books WHERE bid = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstat = conn.prepareStatement(sql)) {
            pstat.setInt(1, bid);
            return pstat.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Book book) {
        String sql = "UPDATE tbl_books SET title=?, author=?, category=? WHERE bid=?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstat = conn.prepareStatement(sql)) {
            pstat.setString(1, book.getTitle());
            pstat.setString(2, book.getAuthor());
            pstat.setString(3, book.getCategory());
            pstat.setInt(4, book.getBid());
            return pstat.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}