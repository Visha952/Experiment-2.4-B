import java.sql.*;
import java.util.Scanner;

public class ProductCRUD {
    static final String URL = "jdbc:mysql://localhost:3306/testdb";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            con.setAutoCommit(false);

            while (true) {
                System.out.println("\n=== Product CRUD Menu ===");
                System.out.println("1. Add Product");
                System.out.println("2. View All Products");
                System.out.println("3. Update Product");
                System.out.println("4. Delete Product");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addProduct(con, sc);
                        break;
                    case 2:
                        viewProducts(con);
                        break;
                    case 3:
                        updateProduct(con, sc);
                        break;
                    case 4:
                        deleteProduct(con, sc);
                        break;
                    case 5:
                        System.out.println("Goodbye!");
                        con.close();
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addProduct(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter product name: ");
        String name = sc.next();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        PreparedStatement ps = con.prepareStatement("INSERT INTO product(name, price) VALUES(?, ?)");
        ps.setString(1, name);
        ps.setDouble(2, price);
        ps.executeUpdate();
        con.commit();
        System.out.println("✅ Product added successfully!");
    }

    static void viewProducts(Connection con) throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM product");
        System.out.println("\nID\tName\tPrice");
        System.out.println("---------------------------");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + "\t" + rs.getString("name") + "\t" + rs.getDouble("price"));
        }
    }

    static void updateProduct(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new price: ");
        double price = sc.nextDouble();

        PreparedStatement ps = con.prepareStatement("UPDATE product SET price=? WHERE id=?");
        ps.setDouble(1, price);
        ps.setInt(2, id);
        int rows = ps.executeUpdate();
        con.commit();

        if (rows > 0) System.out.println("✅ Product updated successfully!");
        else System.out.println("❌ Product not found!");
    }

    static void deleteProduct(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement("DELETE FROM product WHERE id=?");
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        con.commit();

        if (rows > 0) System.out.println("✅ Product deleted successfully!");
        else System.out.println("❌ Product not found!");
    }
}
