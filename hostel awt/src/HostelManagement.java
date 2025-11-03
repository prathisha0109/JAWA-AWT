
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class HostelManagement extends JFrame implements ActionListener {
    JTextField nameField, roomField, contactField;
    JRadioButton maleBtn, femaleBtn, acBtn, nonAcBtn;
    JButton saveBtn, clearBtn, deleteBtn, exitBtn;
    JTextArea displayArea;
    ButtonGroup genderGroup, roomGroup;

    HostelManagement() {
        setTitle("Hostel Management System");
        setSize(750, 650);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(204, 229, 255)); // Light gradient-like background

        // ===== HEADER =====
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(102, 153, 255));
        headerPanel.setBounds(0, 0, 750, 80);
        JLabel title = new JLabel("🏫 HOSTEL MANAGEMENT SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        headerPanel.add(title);
        add(headerPanel);

        // ===== LABELS & INPUTS =====
        JLabel nameLbl = new JLabel("Student Name:");
        nameLbl.setBounds(150, 120, 150, 25);
        nameLbl.setFont(new Font("Arial", Font.BOLD, 14));
        add(nameLbl);

        nameField = new JTextField();
        nameField.setBounds(300, 120, 200, 25);
        add(nameField);

        JLabel genderLbl = new JLabel("Gender:");
        genderLbl.setBounds(150, 170, 150, 25);
        genderLbl.setFont(new Font("Arial", Font.BOLD, 14));
        add(genderLbl);

        maleBtn = new JRadioButton("Male");
        maleBtn.setBounds(300, 170, 70, 25);
        femaleBtn = new JRadioButton("Female");
        femaleBtn.setBounds(380, 170, 100, 25);

        genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        add(maleBtn);
        add(femaleBtn);

        JLabel roomLbl = new JLabel("Room Type:");
        roomLbl.setBounds(150, 220, 150, 25);
        roomLbl.setFont(new Font("Arial", Font.BOLD, 14));
        add(roomLbl);

        acBtn = new JRadioButton("AC");
        acBtn.setBounds(300, 220, 60, 25);
        nonAcBtn = new JRadioButton("Non-AC");
        nonAcBtn.setBounds(380, 220, 100, 25);

        roomGroup = new ButtonGroup();
        roomGroup.add(acBtn);
        roomGroup.add(nonAcBtn);
        add(acBtn);
        add(nonAcBtn);

        JLabel roomNoLbl = new JLabel("Room No:");
        roomNoLbl.setBounds(150, 270, 150, 25);
        roomNoLbl.setFont(new Font("Arial", Font.BOLD, 14));
        add(roomNoLbl);

        roomField = new JTextField();
        roomField.setBounds(300, 270, 200, 25);
        add(roomField);

        JLabel contactLbl = new JLabel("Contact:");
        contactLbl.setBounds(150, 320, 150, 25);
        contactLbl.setFont(new Font("Arial", Font.BOLD, 14));
        add(contactLbl);

        contactField = new JTextField();
        contactField.setBounds(300, 320, 200, 25);
        add(contactField);

        // ===== BUTTONS =====
        saveBtn = new JButton("💾 Save");
        saveBtn.setBounds(100, 380, 120, 40);
        saveBtn.setBackground(new Color(0, 204, 102));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Arial", Font.BOLD, 15));
        saveBtn.setFocusPainted(false);
        add(saveBtn);

        clearBtn = new JButton("🧹 Clear");
        clearBtn.setBounds(250, 380, 120, 40);
        clearBtn.setBackground(new Color(255, 204, 0));
        clearBtn.setFont(new Font("Arial", Font.BOLD, 15));
        clearBtn.setFocusPainted(false);
        add(clearBtn);

        deleteBtn = new JButton("🗑️ Delete");
        deleteBtn.setBounds(400, 380, 120, 40);
        deleteBtn.setBackground(new Color(255, 140, 0));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFont(new Font("Arial", Font.BOLD, 15));
        deleteBtn.setFocusPainted(false);
        add(deleteBtn);

        exitBtn = new JButton("❌ Exit");
        exitBtn.setBounds(550, 380, 120, 40);
        exitBtn.setBackground(new Color(255, 77, 77));
        exitBtn.setFont(new Font("Arial", Font.BOLD, 15));
        exitBtn.setFocusPainted(false);
        add(exitBtn);

        // ===== DISPLAY AREA =====
        displayArea = new JTextArea();
        displayArea.setBounds(80, 460, 580, 120);
        displayArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        add(displayArea);

        // ===== BUTTON ACTIONS =====
        saveBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == saveBtn) {
            String name = nameField.getText();
            String gender = maleBtn.isSelected() ? "Male" : (femaleBtn.isSelected() ? "Female" : "");
            String roomType = acBtn.isSelected() ? "AC" : (nonAcBtn.isSelected() ? "Non-AC" : "");
            String roomNo = roomField.getText();
            String contact = contactField.getText();

            if (name.isEmpty() || gender.isEmpty() || roomType.isEmpty() || roomNo.isEmpty() || contact.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            displayArea.append(name + "    " + gender + "    " + roomType + "    " + roomNo + "    " + contact + "\n");
            JOptionPane.showMessageDialog(this, "Record Saved Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } 
        else if (e.getSource() == clearBtn) {
            nameField.setText("");
            genderGroup.clearSelection();
            roomGroup.clearSelection();
            roomField.setText("");
            contactField.setText("");
        } 
        else if (e.getSource() == deleteBtn) {
            String nameToDelete = nameField.getText().trim();
            if (nameToDelete.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter the Student Name to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String[] lines = displayArea.getText().split("\n");
            StringBuilder updatedText = new StringBuilder();
            boolean found = false;

            for (String line : lines) {
                if (!line.startsWith(nameToDelete + " ")) {
                    updatedText.append(line).append("\n");
                } else {
                    found = true;
                }
            }

            if (found) {
                displayArea.setText(updatedText.toString());
                JOptionPane.showMessageDialog(this, "Record deleted successfully!", "Deleted", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "No record found with that name.", "Not Found", JOptionPane.WARNING_MESSAGE);
            }
        } 
        else if (e.getSource() == exitBtn) {
            int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Exit", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        new HostelManagement();
    }
}
