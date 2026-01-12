package Controller;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLSyntaxErrorException;
import java.util.Scanner;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;


import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.Border;
public class PhotoVideoRentalSystem extends JFrame{
    static JFrame frame = new JFrame();
    static JPanel loginPanel = new JPanel();
    static JPanel mainMenu = new JPanel();
    static JPanel deleteTablePanel = new JPanel();
    static JPanel populateTablePanel = new JPanel();
    static JPanel customerInfoPanel = new JPanel();
    static JPanel managerInfoPanel = new JPanel();
    static JPanel repairmanInfoPanel = new JPanel();
    static JPanel equipInfoInfoPanel = new JPanel();
    static JPanel rentalInfoPanel = new JPanel();
    static JPanel managesInfoPanel = new JPanel();
    static JPanel rentsInfoPanel = new JPanel();
    static JPanel paymentInfoPanel = new JPanel();
    static JPanel custManInfoPanel = new JPanel();
    static JPanel audioInfoPanel = new JPanel();
    static JPanel audioPropertiesInfoPanel = new JPanel();

    static Database db = null;
    public static void main(String[] args) {

        frame.setTitle("Photo and Video Equipment Rental System");
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        login();
    }

    public static void login() {
    loginPanel.removeAll();
    loginPanel.setBounds(0, 0, 400, 400);
    loginPanel.setLayout(null);

    JLabel title = new JLabel();
    title.setText("== LOG IN ==");
    title.setBounds(100, 0, 200, 25);

    JLabel user = new JLabel();
    user.setText("Username: ");
    user.setBounds(30, 25, 100, 25);

    JLabel pass = new JLabel();
    pass.setText("Password: ");
    pass.setBounds(30, 50, 100, 25);

    JTextField userText = new JTextField();
    userText.setBounds(100, 25, 80, 22);

    JPasswordField passText = new JPasswordField();
    passText.setBounds(100, 53, 80, 22);

    JButton loginButton = new JButton("Log in");
    loginButton.setBounds(100, 80, 80, 22);
    loginButton.addActionListener(e -> {
        try {
            String username = userText.getText().trim();
            String password = new String(passText.getPassword()).trim();

            System.out.println("Username = '" + username + "'");
            System.out.println("Password length = " + password.length());

            db = new Database(username, password);
            if (!db.issueFound()) {
                mainMenu();
            }
        } catch (ClassNotFoundException ex) {
            frame.dispose();
            throw new RuntimeException(ex);
        }
    });

    loginPanel.setVisible(false);
    loginPanel.add(title);
    loginPanel.add(user);
    loginPanel.add(pass);
    loginPanel.add(loginButton);
    loginPanel.add(userText);
    loginPanel.add(passText);

    loginPanel.setVisible(true);
    frame.add(loginPanel);
    frame.setVisible(true);
}

    public static void mainMenu() {
        mainMenu.setVisible(false);
        JLabel title = new JLabel();

        mainMenu.setBounds(0, 0, 400, 400);
        mainMenu.setLayout(null);

        title.setText("== System Menu ==");
        title.setBounds(88, 0, 200, 25);

        JTextField customQueryField = new JTextField();
        customQueryField.setBounds(45, 180, 100, 22);

        JButton customQueryButton = new JButton("Custom Query");
        customQueryButton.setBounds(45, 150, 200, 22);
        customQueryButton.addActionListener(e -> db.executeStatement(customQueryField.getText()));
        
        JButton createTableButton = new JButton("Create Tables");
        createTableButton.setBounds(45, 30, 200, 22);
        createTableButton.addActionListener(e -> {
            try {
                createTables(db);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        });

        JButton deleteTableButton = new JButton("Delete Tables");
        deleteTableButton.setBounds(45, 60, 200, 22);
        deleteTableButton.addActionListener(e -> {
            try {
                deleteTablesGui(db);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        });

        JButton queryTableSelect = new JButton("View All Records From Table");
        queryTableSelect.setBounds(45, 90, 200, 22);
        queryTableSelect.addActionListener(e -> viewTableRecords(db));

        JButton exitProgramButton = new JButton("TERMINATE");
        exitProgramButton.setBounds(200, 300, 125, 25);
        exitProgramButton.addActionListener(e -> System.exit(0));

        JButton populateTableButton = new JButton("Populate Tables");
        populateTableButton.setBounds(45, 120, 200, 22);
        populateTableButton.addActionListener(e -> populateTablesGui(db));
        mainMenu.add(title);
        mainMenu.add(createTableButton);
        mainMenu.add(deleteTableButton);
        mainMenu.add(queryTableSelect);
        mainMenu.add(populateTableButton);
        mainMenu.add(exitProgramButton);
        mainMenu.add(customQueryButton);
        mainMenu.add(customQueryField);

        loginPanel.setVisible(false);
        deleteTablePanel.setVisible(false);
        populateTablePanel.setVisible(false);
        customerInfoPanel.setVisible(false);
        managerInfoPanel.setVisible(false);
        repairmanInfoPanel.setVisible(false);
        equipInfoInfoPanel.setVisible(false);
        rentalInfoPanel.setVisible(false);
        rentsInfoPanel.setVisible(false);
        paymentInfoPanel.setVisible(false);
        custManInfoPanel.setVisible(false);
        audioInfoPanel.setVisible(false);
        audioPropertiesInfoPanel.setVisible(false);
        mainMenu.setVisible(true);
        frame.add(mainMenu);
        frame.invalidate();
        frame.validate();
        frame.repaint();
    }

    public static void viewTableRecords(Database db){
        String[] tables = {
            "CUSTOMER",
            "MANAGER",
            "REPAIRMAN",
            "RENTAL_INFO",
            "EQUIPMENT_INFO",
            "RENTS",
            "MANAGES",
            "PAYMENT_INFO",
            "CUSTOMER_MANAGER_INFO",
            "AUDIO_INFO",
            "AUDIO_PROPERTIES"
        };

        String table = (String) JOptionPane.showInputDialog(
                frame,
                "Choose a table:",
                "View Records",
                JOptionPane.QUESTION_MESSAGE,
                null,
                tables,
                tables[0]
        );

        if (table == null) return;
        
         try {
            String sql = "SELECT * FROM " + table;
            ResultSet rs = db.getStatement().executeQuery(sql);

            StringBuilder sb = new StringBuilder();
            java.sql.ResultSetMetaData md = rs.getMetaData();
            int cols = md.getColumnCount();

            
            for (int i = 1; i <= cols; i++) {
                sb.append(md.getColumnName(i)).append("\t");
            }
            sb.append("\n");

            
            while (rs.next()) {
                for (int i = 1; i <= cols; i++) {
                    sb.append(rs.getString(i)).append("\t");
                }
                sb.append("\n");
            }

            javax.swing.JTextArea area = new javax.swing.JTextArea(sb.toString(), 20, 50);
            area.setEditable(false);
            javax.swing.JScrollPane scroll = new javax.swing.JScrollPane(area);

            JOptionPane.showMessageDialog(
                    frame,
                    scroll,
                    "Records from " + table,
                    JOptionPane.PLAIN_MESSAGE
            );

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Error viewing table '" + table + "':\n" + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            ex.printStackTrace();
        }
        
    }
    
    public static void populateTablesGui(Database db) {
    populateTablePanel.removeAll();
    populateTablePanel.setBounds(0, 0, 400, 400);
    populateTablePanel.setLayout(null);

    JLabel title = new JLabel("== POPULATE TABLE ==");
    title.setBounds(110, 0, 200, 25);

    JLabel tableLabel = new JLabel("Table:");
    tableLabel.setBounds(30, 25, 100, 25);

    String[] tables = {
            "CUSTOMER",
            "MANAGER",
            "REPAIRMAN",
            "EQUIPMENT_INFO",
            "RENTAL_INFO",
            "RENTS",
            "PAYMENT_INFO",
            "CUSTOMER_MANAGER_INFO",
            "MANAGES",
            "AUDIO_INFO",
            "AUDIO_PROPERTIES"
    };

    JComboBox<String> tableDropdown = new JComboBox<>(tables);
    tableDropdown.setBounds(100, 25, 200, 22);

    JLabel feedback = new JLabel("");
    feedback.setBounds(30, 250, 300, 25);

    JButton backButton = new JButton("Back");
    backButton.setBounds(140, 300, 100, 25);
    backButton.addActionListener(e -> mainMenu());

    JButton populateAllTablesButton = new JButton("Populate All");
    populateAllTablesButton.setBounds(25, 80, 150, 22);
    populateAllTablesButton.addActionListener(e -> {
        try {
            populateAllTables(db);
            if (db.issueFound()) {
                feedback.setText("Could not populate tables");
            } else {
                feedback.setText("All tables populated");
            }
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    });

    JButton populateSpecificTableButton = new JButton("Populate Table");
    populateSpecificTableButton.setBounds(200, 80, 150, 22);
    populateSpecificTableButton.addActionListener(e -> {
        String choice = (String) tableDropdown.getSelectedItem();
        if (choice == null) return;

        if (choice.equals("CUSTOMER")) {
            customerInfoGui(db);
        } else if (choice.equals("MANAGER")) {
            managerInfoGui();
        } else if (choice.equals("REPAIRMAN")) {
            repairmanInfoGui();
        } else if (choice.equals("EQUIPMENT_INFO")) {
            equipInfoGui();
        } else if (choice.equals("RENTAL_INFO")) {
            rentalInfoGui();
        } else if (choice.equals("RENTS")) {
            rentsInfoGui();
        } else if (choice.equals("PAYMENT_INFO")) {
            paymentInfoGui();
        } else if (choice.equals("CUSTOMER_MANAGER_INFO")) {
            custManInfoGui();
        } else if (choice.equals("MANAGES")) {
            managesInfoGui();
        } else if (choice.equals("AUDIO_INFO")) {
            audioInfoGui();
        } else if (choice.equals("AUDIO_PROPERTIES")) {
            audioPropertiesInfoGui();
        } else {
            feedback.setText("Table does not exist");
        }
    });

    mainMenu.setVisible(false);
    populateTablePanel.add(title);
    populateTablePanel.add(tableLabel);
    populateTablePanel.add(tableDropdown);
    populateTablePanel.add(populateAllTablesButton);
    populateTablePanel.add(populateSpecificTableButton);
    populateTablePanel.add(feedback);
    populateTablePanel.add(backButton);

    populateTablePanel.setVisible(true);
    frame.add(populateTablePanel);
    frame.setVisible(true);
}

    public static void customerInfoGui(Database db) {
        customerInfoPanel.removeAll();
        customerInfoPanel.setBounds(0, 0, 400, 400);
        customerInfoPanel.setLayout(null);

        JLabel feedback = new JLabel();
        feedback.setText("");
        feedback.setBounds(30, 250, 200, 25);

        JLabel title = new JLabel();
        title.setText("== CUSTOMER ==");
        title.setBounds(100, 0, 200, 25);

        JLabel custIdText = new JLabel();
        custIdText.setText("Customer ID: ");
        custIdText.setBounds(30, 25, 100, 25);

        JTextField custId = new JTextField();
        custId.setBounds(120, 25, 80, 22);

        JLabel custNameText = new JLabel();
        custNameText.setText("Customer Name: ");
        custNameText.setBounds(30, 50, 100, 25);

        JTextField custName = new JTextField();
        custName.setBounds(120, 50, 80, 22);

        JLabel dobText = new JLabel();
        dobText.setText("DOB: ");
        dobText.setBounds(30, 75, 100, 25);

        JTextField dob = new JTextField();
        dob.setBounds(120, 75, 80, 22);

        JLabel contactText = new JLabel();
        contactText.setText("Contact Info: ");
        contactText.setBounds(30, 100, 100, 25);

        JTextField contact = new JTextField();
        contact.setBounds(120, 100, 80, 22);

        JLabel idTypeText = new JLabel();
        idTypeText.setText("ID Type: ");
        idTypeText.setBounds(30, 125, 100, 25);

        JTextField idType = new JTextField();
        idType.setBounds(120, 125, 80, 22);

        JButton backButton = new JButton("Back");
        backButton.setBounds(100, 300, 100, 25);
        backButton.addActionListener(e -> mainMenu());

        JButton populateCustomerTableButton = new JButton("Insert Record");
        populateCustomerTableButton.setBounds(250, 300, 120, 22);
        populateCustomerTableButton.addActionListener(e -> {
            try {
                Customer tmp = new Customer("'" + custId.getText() + "'",
                        "'" + custName.getText()+ "'",
                        "TO_DATE('" + dob.getText()+ "'",
                        "'" + contact.getText()+ "'",
                        "'" + idType.getText()+ "'");

                String query = "insert into CUSTOMER VALUES(" + tmp.getCustomer_id() + ", " + tmp.getCustomer_name() + ", "
                        + tmp.getDob() + ", " + tmp.getContact_info() + ", " + tmp.getId_type() + ")";
                db.executeStatement(query);
                if(db.issueFound()) {
                    feedback.setText("Could not insert record");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                feedback.setText("Error inserting record");
            }
        });

        populateTablePanel.setVisible(false);
        customerInfoPanel.add(title);
        customerInfoPanel.add(custIdText);
        customerInfoPanel.add(custId);
        customerInfoPanel.add(custNameText);
        customerInfoPanel.add(custName);
        customerInfoPanel.add(dobText);
        customerInfoPanel.add(dob);
        customerInfoPanel.add(contactText);
        customerInfoPanel.add(contact);
        customerInfoPanel.add(idType);
        customerInfoPanel.add(idTypeText);
        customerInfoPanel.add(backButton);
        customerInfoPanel.add(feedback);
        customerInfoPanel.add(populateCustomerTableButton);
        custManInfoPanel.setVisible(true);
        frame.add(customerInfoPanel);
        frame.setVisible(true);
    }
    public static void managerInfoGui() {
        System.out.println("YES'");
    }
    public static void repairmanInfoGui() {
        System.out.println("YES");

    }
    public static void equipInfoGui() {
        System.out.println("YES");

    }
    public static void rentalInfoGui() {
        System.out.println("YES");

    }
    public static void rentsInfoGui() {
        System.out.println("YES");

    }
    public static void paymentInfoGui() {
        System.out.println("YES");

    }
    public static void custManInfoGui() {
        System.out.println("YES");

    }
    public static void managesInfoGui() {
        System.out.println("YES");

    }
    public static void audioInfoGui() {
        System.out.println("YES");

    }
    public static void audioPropertiesInfoGui() {
        System.out.println("YES");

    }
    public static void populateAllTables(Database db) throws SQLException, InterruptedException {

    String popCustTable =
            "INSERT INTO CUSTOMER VALUES(" +
            "'0002', 'Johnathan Smythe', '2003-08-21', '647-278-9110', 'License')";

    String popManTable =
            "INSERT INTO MANAGER VALUES(" +
            "9999, 'Takemaru Manager')";

    String popRepairmanTable =
            "INSERT INTO REPAIRMAN VALUES(" +
            "5555, 9999, 'John Repair')";

    String popRentalInfoTable =
            "INSERT INTO RENTAL_INFO VALUES(" +
            "1111, 'Rented', '123 Road Street', '123 Road Street')";

    String popEquipInfoTable =
            "INSERT INTO EQUIPMENT_INFO VALUES(" +
            "'001', 1111, 9999, 5555, 'Camera')";

    String popRentsTable =
            "INSERT INTO RENTS VALUES(" +
            "'0002', '999', 1111)";

    String popManagesTable =
            "INSERT INTO MANAGES VALUES(" +
            "9999, '001')";

    String popPaymentInfoTable =
            "INSERT INTO PAYMENT_INFO VALUES(" +
            "'999', 10, '2003-08-21', '0002')";

    String popCustManTable =
            "INSERT INTO CUSTOMER_MANAGER_INFO VALUES(" +
            "'0002', 9999)";

    String popAudioInfoTable =
            "INSERT INTO AUDIO_INFO VALUES(" +
            "'001', 'Microphone', 'Blue Yeti Mic')";

    String popAudioPropertiesTable =
            "INSERT INTO AUDIO_PROPERTIES VALUES(" +
            "'Blue Yeti Mic', '25 dB')";

    Thread.sleep(1000);
    db.executeStatement(popCustTable);
    Thread.sleep(5);
    db.executeStatement(popManTable);
    Thread.sleep(5);
    db.executeStatement(popRepairmanTable);
    Thread.sleep(5);
    db.executeStatement(popRentalInfoTable);
    Thread.sleep(5);
    db.executeStatement(popEquipInfoTable);
    Thread.sleep(5);
    db.executeStatement(popRentsTable);
    Thread.sleep(5);
    db.executeStatement(popManagesTable);
    Thread.sleep(5);
    db.executeStatement(popPaymentInfoTable);
    Thread.sleep(5);
    db.executeStatement(popCustManTable);
    Thread.sleep(5);
    db.executeStatement(popAudioInfoTable);
    Thread.sleep(5);
    db.executeStatement(popAudioPropertiesTable);
    Thread.sleep(5);
}

public static void createTables(Database db) throws SQLException, InterruptedException {

    String createCustTable =
            "CREATE TABLE IF NOT EXISTS CUSTOMER (" +
            "  customer_id   TEXT NOT NULL PRIMARY KEY," +
            "  customer_name TEXT NOT NULL," +
            "  DOB           TEXT NOT NULL," +          
            "  contact_info  TEXT NOT NULL," +
            "  idType        TEXT" +
            ")";

    String createManagerTable =
            "CREATE TABLE IF NOT EXISTS MANAGER (" +
            "  manager_id   INTEGER NOT NULL PRIMARY KEY," +
            "  manager_name TEXT" +
            ")";

    String createRepairmanTable =
            "CREATE TABLE IF NOT EXISTS REPAIRMAN (" +
            "  repair_id      INTEGER NOT NULL PRIMARY KEY," +
            "  manager_id     INTEGER NOT NULL," +
            "  repairman_name TEXT," +
            "  FOREIGN KEY (manager_id) REFERENCES MANAGER(manager_id)" +
            ")";

    String createRentalInfoTable =
            "CREATE TABLE IF NOT EXISTS RENTAL_INFO (" +
            "  rental_id     INTEGER NOT NULL PRIMARY KEY," +
            "  rental_status TEXT NOT NULL," +
            "  drop_off      TEXT NOT NULL," +
            "  pick_up       TEXT NOT NULL" +
            ")";

    String createEquipmentInfoTable =
            "CREATE TABLE IF NOT EXISTS EQUIPMENT_INFO (" +
            "  equipment_id   TEXT NOT NULL PRIMARY KEY," +
            "  rental_id      INTEGER NOT NULL," +
            "  manager_id     INTEGER NOT NULL," +
            "  repair_id      INTEGER NOT NULL," +
            "  equipment_name TEXT NOT NULL," +
            "  FOREIGN KEY (manager_id) REFERENCES MANAGER(manager_id)," +
            "  FOREIGN KEY (repair_id)  REFERENCES REPAIRMAN(repair_id)," +
            "  FOREIGN KEY (rental_id)  REFERENCES RENTAL_INFO(rental_id)" +
            ")";

    String createRentsTable =
            "CREATE TABLE IF NOT EXISTS RENTS (" +
            "  customer_id TEXT NOT NULL," +
            "  payment_id  TEXT NOT NULL," +
            "  rental_id   INTEGER NOT NULL" +
            ")";

    String createManagesTable =
            "CREATE TABLE IF NOT EXISTS MANAGES (" +
            "  manager_id   INTEGER NOT NULL," +
            "  equipment_id TEXT NOT NULL," +
            "  PRIMARY KEY (manager_id, equipment_id)," +
            "  FOREIGN KEY (manager_id)   REFERENCES MANAGER(manager_id)," +
            "  FOREIGN KEY (equipment_id) REFERENCES EQUIPMENT_INFO(equipment_id)" +
            ")";

    String createPaymentInfoTable =
            "CREATE TABLE IF NOT EXISTS PAYMENT_INFO (" +
            "  payment_id   TEXT NOT NULL PRIMARY KEY," +
            "  amount       REAL," +
            "  payment_date TEXT," +
            "  customer_id  TEXT NOT NULL," +
            "  FOREIGN KEY (customer_id) REFERENCES CUSTOMER(customer_id)" +
            ")";

    String createCustManInfoTable =
            "CREATE TABLE IF NOT EXISTS CUSTOMER_MANAGER_INFO (" +
            "  customer_id TEXT NOT NULL PRIMARY KEY," +
            "  manager_id  INTEGER NOT NULL," +
            "  FOREIGN KEY (customer_id) REFERENCES CUSTOMER(customer_id)," +
            "  FOREIGN KEY (manager_id)  REFERENCES MANAGER(manager_id)" +
            ")";

    String createAudioInfoTable =
            "CREATE TABLE IF NOT EXISTS AUDIO_INFO (" +
            "  equipment_id TEXT NOT NULL," +
            "  audio_type   TEXT," +
            "  audio_name   TEXT," +
            "  PRIMARY KEY (audio_name, audio_type)," +
            "  FOREIGN KEY (equipment_id) REFERENCES EQUIPMENT_INFO(equipment_id)" +
            ")";

    String createAudioPropertiesTable =
            "CREATE TABLE IF NOT EXISTS AUDIO_PROPERTIES (" +
            "  audio_name    TEXT NOT NULL PRIMARY KEY," +
            "  decibel_level TEXT DEFAULT '0 dB'" +
            ")";

    db.executeStatement(createCustTable);
    Thread.sleep(5);
    db.executeStatement(createManagerTable);
    Thread.sleep(5);
    db.executeStatement(createRepairmanTable);
    Thread.sleep(5);
    db.executeStatement(createRentalInfoTable);
    Thread.sleep(5);
    db.executeStatement(createEquipmentInfoTable);
    Thread.sleep(5);
    db.executeStatement(createRentsTable);
    Thread.sleep(5);
    db.executeStatement(createManagesTable);
    Thread.sleep(5);
    db.executeStatement(createPaymentInfoTable);
    Thread.sleep(5);
    db.executeStatement(createCustManInfoTable);
    Thread.sleep(5);
    db.executeStatement(createAudioInfoTable);
    Thread.sleep(5);
    db.executeStatement(createAudioPropertiesTable);
    Thread.sleep(5);
}

   public static void deleteTablesGui(Database db) throws SQLException {
    deleteTablePanel.removeAll();
    deleteTablePanel.setBounds(0, 0, 400, 400);
    deleteTablePanel.setLayout(null);

    JLabel title = new JLabel("== DELETE TABLE ==");
    title.setBounds(120, 0, 200, 25);

    JLabel tableLabel = new JLabel("Table:");
    tableLabel.setBounds(30, 25, 100, 25);

    
    String[] tables = {
            "CUSTOMER",
            "MANAGER",
            "REPAIRMAN",
            "EQUIPMENT_INFO",
            "RENTAL_INFO",
            "RENTS",
            "MANAGES",
            "PAYMENT_INFO",
            "CUSTOMER_MANAGER_INFO",
            "AUDIO_INFO",
            "AUDIO_PROPERTIES"
    };

    JComboBox<String> tableDropdown = new JComboBox<>(tables);
    tableDropdown.setBounds(100, 25, 200, 22);

    JLabel feedback = new JLabel("");
    feedback.setBounds(30, 250, 300, 25);

    JButton backButton = new JButton("Back");
    backButton.setBounds(140, 300, 100, 25);
    backButton.addActionListener(e -> mainMenu());

    JButton deleteSpecificTableButton = new JButton("Delete Table");
    deleteSpecificTableButton.setBounds(25, 80, 150, 22);
    deleteSpecificTableButton.addActionListener(e -> {
        try {
            String table = (String) tableDropdown.getSelectedItem();
            deleteSpecificTable(db, table);

            if (db.issueFound()) {
                feedback.setText("Table could not be deleted");
            } else {
                feedback.setText(table + " deleted successfully");
            }
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    });

    JButton deleteAllTableButton = new JButton("Delete All Tables");
    deleteAllTableButton.setBounds(200, 80, 150, 22);
    deleteAllTableButton.addActionListener(e -> {
        try {
            deleteTables(db);

            if (db.issueFound()) {
                feedback.setText("Tables could not be deleted");
            } else {
                feedback.setText("All tables deleted successfully");
            }
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    });

    mainMenu.setVisible(false);
    deleteTablePanel.add(title);
    deleteTablePanel.add(tableLabel);
    deleteTablePanel.add(tableDropdown);
    deleteTablePanel.add(deleteSpecificTableButton);
    deleteTablePanel.add(deleteAllTableButton);
    deleteTablePanel.add(feedback);
    deleteTablePanel.add(backButton);

    deleteTablePanel.setVisible(true);
    frame.add(deleteTablePanel);
    frame.setVisible(true);
}

public static void deleteTables(Database db) throws SQLException {
    db.executeStatement("DROP TABLE IF EXISTS CUSTOMER_MANAGER_INFO");
    db.executeStatement("DROP TABLE IF EXISTS AUDIO_PROPERTIES");
    db.executeStatement("DROP TABLE IF EXISTS AUDIO_INFO");
    db.executeStatement("DROP TABLE IF EXISTS PAYMENT_INFO");
    db.executeStatement("DROP TABLE IF EXISTS MANAGES");
    db.executeStatement("DROP TABLE IF EXISTS RENTS");
    db.executeStatement("DROP TABLE IF EXISTS EQUIPMENT_INFO");
    db.executeStatement("DROP TABLE IF EXISTS RENTAL_INFO");
    db.executeStatement("DROP TABLE IF EXISTS REPAIRMAN");
    db.executeStatement("DROP TABLE IF EXISTS MANAGER");
    db.executeStatement("DROP TABLE IF EXISTS CUSTOMER");
}

   public static void deleteSpecificTable(Database db, String table) throws SQLException {
    db.executeStatement("DROP TABLE IF EXISTS " + table);
    }

}

