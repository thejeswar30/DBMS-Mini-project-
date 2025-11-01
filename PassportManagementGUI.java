import javax.swing.*;
import java.awt.*;
import java.util.*;

class PassportApplication {
    String name;
    int age;
    String address;
    String passportType;
    String status;

    PassportApplication(String name, int age, String address, String passportType) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.passportType = passportType;
        this.status = "Pending";
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Address: " + address + ", Passport Type: " + passportType;
    }
}

public class PassportManagementGUI {
    private JFrame frame;
    private java.util.List<PassportApplication> applications = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PassportManagementGUI().createAndShowGUI());
    }

    private void createAndShowGUI() {
        frame = new JFrame("Passport Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        showMainMenu();
        frame.setVisible(true);
    }

    private void showMainMenu() {
        frame.getContentPane().removeAll();
        frame.setLayout(new GridLayout(4, 1, 10, 10));
        frame.getContentPane().setBackground(Color.WHITE);

        JButton applyBtn = new JButton("Apply for Passport");
        JButton statusBtn = new JButton("View Application Status");
        JButton adminBtn = new JButton("Administrator Login");
        JButton exitBtn = new JButton("Exit");

        applyBtn.addActionListener(e -> showApplyForm());
        statusBtn.addActionListener(e -> showStatusForm());
        adminBtn.addActionListener(e -> showAdminLogin());
        exitBtn.addActionListener(e -> frame.dispose());

        frame.add(applyBtn);
        frame.add(statusBtn);
        frame.add(adminBtn);
        frame.add(exitBtn);

        frame.revalidate();
        frame.repaint();
    }

    private void showApplyForm() {
        frame.getContentPane().removeAll();
        frame.setLayout(new GridLayout(6, 2, 5, 5));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel ageLabel = new JLabel("Age:");
        JTextField ageField = new JTextField();

        JLabel addressLabel = new JLabel("Address:");
        JTextField addressField = new JTextField();

        JLabel passportTypeLabel = new JLabel("Passport Type:");
        String[] passportTypes = {"Normal", "Ordinary", "Diplomatic", "Official"};
        JComboBox<String> passportTypeCombo = new JComboBox<>(passportTypes);

        JButton submitBtn = new JButton("Submit");
        JButton backBtn = new JButton("Back");

        submitBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String ageText = ageField.getText().trim();
            String address = addressField.getText().trim();
            String passportType = (String) passportTypeCombo.getSelectedItem();

            if (name.isEmpty() || ageText.isEmpty() || address.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int age;
            try {
                age = Integer.parseInt(ageText);
                if (age <= 0) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid age (> 0)", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Age must be a numeric value", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            PassportApplication app = new PassportApplication(name, age, address, passportType);
            applications.add(app);

            JOptionPane.showMessageDialog(frame, "Application submitted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            showMainMenu();
        });

        backBtn.addActionListener(e -> showMainMenu());

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(ageLabel);
        frame.add(ageField);
        frame.add(addressLabel);
        frame.add(addressField);
        frame.add(passportTypeLabel);
        frame.add(passportTypeCombo);
        frame.add(submitBtn);
        frame.add(backBtn);

        frame.revalidate();
        frame.repaint();
    }

    private void showStatusForm() {
        frame.getContentPane().removeAll();
        frame.setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new BorderLayout());
        JLabel promptLabel = new JLabel("Enter your Name:");
        JTextField nameField = new JTextField();

        inputPanel.add(promptLabel, BorderLayout.NORTH);
        inputPanel.add(nameField, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton checkBtn = new JButton("Check Status");
        JButton backBtn = new JButton("Back");

        checkBtn.addActionListener(e -> {
            String searchName = nameField.getText().trim();
            if (searchName.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter a name", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean found = false;
            for (PassportApplication app : applications) {
                if (app.name.equalsIgnoreCase(searchName)) {
                    JOptionPane.showMessageDialog(frame,
                            "Application Details:\n" +
                            "Name: " + app.name + "\n" +
                            "Age: " + app.age + "\n" +
                            "Address: " + app.address + "\n" +
                            "Passport Type: " + app.passportType + "\n" +
                            "Status: " + app.status,
                            "Application Status", JOptionPane.INFORMATION_MESSAGE);
                    found = true;
                    break;
                }
            }
            if (!found) {
                JOptionPane.showMessageDialog(frame, "No application found for this name.", "Information", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        backBtn.addActionListener(e -> showMainMenu());

        buttonPanel.add(checkBtn);
        buttonPanel.add(backBtn);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(buttonPanel, BorderLayout.CENTER);

        frame.revalidate();
        frame.repaint();
    }

    private void showAdminLogin() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        panel.add(userLabel);
        panel.add(userField);
        panel.add(passLabel);
        panel.add(passField);

        int result = JOptionPane.showConfirmDialog(frame, panel, "Admin Login", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String user = userField.getText().trim();
            String pass = new String(passField.getPassword()).trim();
            if ("admin".equals(user) && "pass123".equals(pass)) {
                showAdminPanel();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid credentials! Please try again.", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showAdminPanel() {
        frame.getContentPane().removeAll();
        frame.setLayout(new BorderLayout());

        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (int i = 0; i < applications.size(); i++) {
            PassportApplication app = applications.get(i);
            if ("Pending".equals(app.status)) {
                listModel.addElement(i + ": " + app.toString());
            }
        }

        JList<String> appList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(appList);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton approveBtn = new JButton("Approve");
        JButton rejectBtn = new JButton("Reject");
        JButton backBtn = new JButton("Back");

        buttonPanel.add(approveBtn);
        buttonPanel.add(rejectBtn);
        buttonPanel.add(backBtn);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        approveBtn.addActionListener(e -> {
            int selected = appList.getSelectedIndex();
            if (selected == -1) {
                JOptionPane.showMessageDialog(frame, "Please select an application to approve.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String selectedValue = listModel.elementAt(selected);
            int idx = Integer.parseInt(selectedValue.split(":")[0]);
            applications.get(idx).status = "Approved";
            listModel.remove(selected);
            JOptionPane.showMessageDialog(frame, "Application Approved Successfully!", "Approved", JOptionPane.INFORMATION_MESSAGE);
        });

        rejectBtn.addActionListener(e -> {
            int selected = appList.getSelectedIndex();
            if (selected == -1) {
                JOptionPane.showMessageDialog(frame, "Please select an application to reject.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String selectedValue = listModel.elementAt(selected);
            int idx = Integer.parseInt(selectedValue.split(":")[0]);
            applications.get(idx).status = "Rejected";
            listModel.remove(selected);
            JOptionPane.showMessageDialog(frame, "Application Rejected Successfully!", "Rejected", JOptionPane.INFORMATION_MESSAGE);
        });

        backBtn.addActionListener(e -> showMainMenu());

        frame.revalidate();
        frame.repaint();
    }
}
