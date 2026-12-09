import io.github.cdimascio.dotenv.Dotenv;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class BikeView extends JFrame {
    private final JPanel contentPane;
    private JTable table;
    private JTextField textField;
    private final Dotenv dotenv = Dotenv.load();

    /*
     * launch app
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            
            // public void run() {
                try {
                    BikeView frame = new BikeView();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            // }
        });
    }

    /*
     * bike view
     */
    public BikeView() {
        setFont(new Font("Dialog", Font.BOLD | Font.ITALIC, 12));
        setTitle("BikeShopDB");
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
                new String[] { "Bike ID", "Brand", "Model", "Color", "Customer ID"}));
        scrollPane.setViewportView(table);

        textField = new JTextField();
        textField.setBounds(10,20,200,25); 
        contentPane.add(textField);
        textField.setColumns(10);
        JButton btnNewButton = new JButton("Search");
        btnNewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = textField.getText();
                String searchQuery = "SELECT * FROM bicycle WHERE Brand LIKE ?";
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    // System.out.printf("Driver loaded");
                    Connection cxn = DriverManager.getConnection(
                            dotenv.get("DB_URL"),
                            dotenv.get("DB_USER"),
                            dotenv.get("DB_PASSWORD"));
                            // System.out.printf("DB connected");
                    PreparedStatement pst = cxn.prepareStatement(searchQuery);
                    pst.setString(1, "%" + id + "%");
                    ResultSet rs = pst.executeQuery();
                    // System.out.printf("RS: %s", rs.isBeforeFirst());
                    DefaultTableModel tb1Model = (DefaultTableModel) table.getModel();
                    tb1Model.setRowCount(0);
                    // System.out.printf("Searching query: %s", pst);
                    while (rs.next()) {
                        // System.out.printf("Entering while");
                        String ID = String.valueOf(rs.getInt("Bike_id"));
                        String Brand = rs.getString("Brand");
                        String Model = rs.getString("Model");
                        String Color = rs.getString("Color");
                        String Customer_id = String.valueOf(rs.getInt("Customer_id"));

                        String tbData[] = { ID, Brand, Model, Color, Customer_id };
                        tb1Model.addRow(tbData);
                        // System.out.printf(java.util.Arrays.toString(tbData));
                    }
                } catch (ClassNotFoundException | SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
        btnNewButton.setBounds(220, 20, 100, 25);
        contentPane.add(btnNewButton);
    }
}