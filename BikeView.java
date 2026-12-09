import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class BikeView extends JFrame {
    /*
     * TO DO:
     * Create JDBC
     */

    private JPanel contentPane;
    private JTable table;
    private JTextField textField;

    /*
     * launch app
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    BikeView frame = new BikeView();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /*
     * bike view
     */
    public BikeView() {
        setFont(new Font("Dialog", Font.BOLD | Font.ITALIC, 12));
        setTitle("BikeShop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 602, 361);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(102, 204, 102));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 70, 529, 217);
        contentPane.add(scrollPane);

        table = new JTable();
        table.setModel(new DefaultTableModel(
                new Object[][] {},
                new String[] { "Bike_id", "Brand", "Model", "Color", "Customer_id" }));
        scrollPane.setViewportView(table);

        JButton btnNewButton = new JButton("Search");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = textField.getText();
                String searchQuery = "SELECT * FROM bicycle WHERE Brand LIKE '%" + id + "%'";
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cxn = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/bicycleshopdb",
                            "root",
                            "Catalystic12345!");
                    PreparedStatement pst = cxn.prepareStatement(searchQuery);
                    ResultSet rs = pst.executeQuery();
                    while (rs.next()) {
                        String ID = String.valueOf(rs.getInt("Bike_id"));
                        String Brand = rs.getString("Brand");
                        String Model = rs.getString("Model");
                        String Color = rs.getString("Color");
                        String Customer_id = String.valueOf(rs.getInt("Customer_id"));

                        String tbData[] = { ID, Brand, Model, Color, Customer_id };
                        DefaultTableModel tbModel = (DefaultTableModel) table.getModel();
                        tbModel.addRow(tbData);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }
}