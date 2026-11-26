import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

class HostelSystem extends JFrame {

    // In-memory database (table models)
    DefaultTableModel roomModel = new DefaultTableModel(
            new String[]{"Room No", "Capacity", "Occupied", "Status"}, 0);
    DefaultTableModel studentModel = new DefaultTableModel(
            new String[]{"Reg No", "Student Name", "Assigned Room"}, 0);

    JTable roomTable = new JTable(roomModel);
    JTable studentTable = new JTable(studentModel);

    public HostelSystem() {
        // Main window setup
        setTitle("Mini Hostel Allocation System");
        setSize(850, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2, 10, 10));

        // ========== LEFT PANEL – Rooms ==========
        JPanel roomPanel = new JPanel(new BorderLayout(5, 5));
        roomPanel.setBorder(BorderFactory.createTitledBorder("1. Hostel Rooms (Select a Room)"));

        JTextField txtRoomNo = new JTextField(5);
        JTextField txtCap = new JTextField("2", 3);
        JButton btnAddRoom = new JButton("Add Room");

        JPanel rTop = new JPanel();
        rTop.add(new JLabel("Room No:"));
        rTop.add(txtRoomNo);
        rTop.add(new JLabel("Beds:"));
        rTop.add(txtCap);
        rTop.add(btnAddRoom);

        roomPanel.add(rTop, BorderLayout.NORTH);
        roomPanel.add(new JScrollPane(roomTable), BorderLayout.CENTER);

        // ========== RIGHT PANEL – Students ==========
        JPanel studPanel = new JPanel(new BorderLayout(5, 5));
        studPanel.setBorder(BorderFactory.createTitledBorder("2. Students (Select a Student)"));

        JTextField txtReg = new JTextField(5);
        JTextField txtName = new JTextField(8);
        JButton btnReg = new JButton("Register");

        JPanel sTop = new JPanel();
        sTop.add(new JLabel("Reg No:"));
        sTop.add(txtReg);
        sTop.add(new JLabel("Name:"));
        sTop.add(txtName);
        sTop.add(btnReg);

        JButton btnAssign = new JButton("Assign to Selected Room");
        JButton btnVacate = new JButton("Vacate Room");

        JPanel sBot = new JPanel();
        sBot.add(btnAssign);
        sBot.add(btnVacate);

        studPanel.add(sTop, BorderLayout.NORTH);
        studPanel.add(new JScrollPane(studentTable), BorderLayout.CENTER);
        studPanel.add(sBot, BorderLayout.SOUTH);

        // Add both panels to the window
        add(roomPanel);
        add(studPanel);

        // ========== Sample Data ==========
        roomModel.addRow(new Object[]{"A-101", 2, 2, "FULL"});
        roomModel.addRow(new Object[]{"A-102", 4, 1, "Available (3 left)"});

        studentModel.addRow(new Object[]{"S101", "David Kamau", "A-101"});
        studentModel.addRow(new Object[]{"S102", "Brian Ochieng", "A-101"});
        studentModel.addRow(new Object[]{"S103", "Faith Wanjiku", "A-102"});
        studentModel.addRow(new Object[]{"S104", "Kevin Kiprop", "Unassigned"});

        // ========== Action 1: Add Room ==========
        btnAddRoom.addActionListener(e -> {
            try {
                String rNo = txtRoomNo.getText().trim();
                int cap = Integer.parseInt(txtCap.getText().trim());
                if (!rNo.isEmpty() && cap > 0) {
                    roomModel.addRow(new Object[]{rNo, cap, 0, "Available (" + cap + " left)"});
                    txtRoomNo.setText("");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Beds capacity must be a valid number!");
            }
        });

        // ========== Action 2: Register Student ==========
        btnReg.addActionListener(e -> {
            if (!txtReg.getText().trim().isEmpty() && !txtName.getText().trim().isEmpty()) {
                studentModel.addRow(new Object[]{
                        txtReg.getText().trim(),
                        txtName.getText().trim(),
                        "Unassigned"
                });
                txtReg.setText("");
                txtName.setText("");
            }
        });

        // ========== Action 3: Assign Room ==========
        btnAssign.addActionListener(e -> {
            int rRow = roomTable.getSelectedRow();
            int sRow = studentTable.getSelectedRow();

            if (rRow == -1 || sRow == -1) {
                JOptionPane.showMessageDialog(this,
                        "Click a Room on the left AND a Student on the right first!");
                return;
            }

            if (!studentModel.getValueAt(sRow, 2).equals("Unassigned")) {
                JOptionPane.showMessageDialog(this,
                        "This student already has a room! Vacate them first.");
                return;
            }

            int cap = (int) roomModel.getValueAt(rRow, 1);
            int occ = (int) roomModel.getValueAt(rRow, 2);

            if (occ >= cap) {
                JOptionPane.showMessageDialog(this,
                        "Denied: Room " + roomModel.getValueAt(rRow, 0) + " is FULL!");
                return;
            }

            occ++;
            roomModel.setValueAt(occ, rRow, 2);
            roomModel.setValueAt(
                    occ == cap ? "FULL" : "Available (" + (cap - occ) + " left)",
                    rRow, 3);
            studentModel.setValueAt(roomModel.getValueAt(rRow, 0), sRow, 2);
        });

        // ========== Action 4: Vacate Room ==========
        btnVacate.addActionListener(e -> {
            int sRow = studentTable.getSelectedRow();
            if (sRow == -1) return;

            String assignedRoom = studentModel.getValueAt(sRow, 2).toString();
            if (assignedRoom.equals("Unassigned")) return;

            for (int i = 0; i < roomModel.getRowCount(); i++) {
                if (roomModel.getValueAt(i, 0).equals(assignedRoom)) {
                    int cap = (int) roomModel.getValueAt(i, 1);
                    int occ = (int) roomModel.getValueAt(i, 2) - 1;
                    roomModel.setValueAt(occ, i, 2);
                    roomModel.setValueAt("Available (" + (cap - occ) + " left)", i, 3);
                    break;
                }
            }
            studentModel.setValueAt("Unassigned", sRow, 2);
        });
    }

    // ========== Main Method ==========
    public static void main(String[] args) {
        // Runs on the Event Dispatch Thread (correct Swing practice)
        SwingUtilities.invokeLater(() -> new HostelSystem().setVisible(true));
    }
}
