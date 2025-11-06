import java.sql.*;
import java.util.Scanner;

public class ProductCRUD {
    static String url = "jdbc:mysql://localhost:3306/yourDB";
    static String user = "root";
    static String password = "yourPassword";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            con.setAutoCommit(false);

            while(true) {
                System.out.println("1. Create 2. Read 3. Update 4. Delete 5. Exit");
                int choice = sc.nextInt();
                sc.nextLine();

                switch(choice) {
                    case 1: // Create
                        System.out.print("ProductName: ");
                        String name = sc.nextLine();
                        System.out.print("Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();
                        PreparedStatement ps = con.prepareStatement(
                                "INSERT INTO Product(ProductName, Price, Quantity) VALUES(?,?,?)");
                        ps.setString(1, name);
                        ps.setDouble(2, price);
                        ps.setInt(3, qty);
                        ps.executeUpdate();
                        con.commit();
                        System.out.println("Product inserted!");
                        break;

                    case 2: // Read
                        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Product");
                        System.out.println("ProductID\tName\tPrice\tQuantity");
                        while(rs.next()) {
                            System.out.println(rs.getInt("ProductID") + "\t" +
                                               rs.getString("ProductName") + "\t" +
                                               rs.getDouble("Price") + "\t" +
                                               rs.getInt("Quantity"));
                        }
                        break;

                    case 3: // Update
                        System.out.print("ProductID to update: ");
                        int pid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Name: ");
                        String newName = sc.nextLine();
                        System.out.print("New Price: ");
                        double newPrice = sc.nextDouble();
                        System.out.print("New Quantity: ");
                        int newQty = sc.nextInt();
                        PreparedStatement psu = con.prepareStatement(
                                "UPDATE Product SET ProductName=?, Price=?, Quantity=? WHERE ProductID=?");
                        psu.setString(1, newName);
                        psu.setDouble(2, newPrice);
                        psu.setInt(3, newQty);
                        psu.setInt(4, pid);
                        psu.executeUpdate();
                        con.commit();
                        System.out.println("Product updated!");
                        break;

                    case 4: // Delete
                        System.out.print("ProductID to delete: ");
                        int delId = sc.nextInt();
                        PreparedStatement psd = con.prepareStatement(
                                "DELETE FROM Product WHERE ProductID=?");
                        psd.setInt(1, delId);
                        psd.executeUpdate();
                        con.commit();
                        System.out.println("Product deleted!");
                        break;

                    case 5: // Exit
                        con.close();
                        System.out.println("Exiting...");
                        System.exit(0);
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
