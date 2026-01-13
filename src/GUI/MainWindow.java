package GUI;

import Factory.PersonFactory;
import DTO.PersonInfo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {
    private final JTable table;
    private final DefaultTableModel model;

    public MainWindow() {
        setTitle("Person Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Updated columns to match Person class
        String[] columns = {"ID","Name", "Surname", "Address","Phone", "Age"};
        model = new DefaultTableModel(columns, 0);
        List<PersonInfo> people = PersonFactory.getPeopleInfo();
        for (PersonInfo p : people) {
            model.addRow(new Object[]{p.id(), p.name(), p.surname(), p.address(), p.phone(), p.age()});
        }
        table = new JTable(model);
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setPreferredWidth(0);
        add(new JScrollPane(table), BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel();
        JButton btnNew = new JButton("New");
        JButton btnEdit = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");

        // Action: New
        btnNew.addActionListener(_ -> {
            EditorPerson editor = new EditorPerson(this, null);
            editor.setVisible(true);
            if (editor.isConfirmed()) {
                PersonInfo p = editor.getPersonInfo();
                model.addRow(new Object[]{p.id(),p.name(), p.surname(), p.address(), p.phone(), p.age()});
            }
        });

        // Action: Edit
        btnEdit.addActionListener(_ -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                // Get data from table to create a temporary Person object
                PersonInfo p = new PersonInfo(
                        (int) model.getValueAt(row, 0),
                        (String) model.getValueAt(row, 1),
                        (String) model.getValueAt(row, 2),
                        (String) model.getValueAt(row,3),
                        (String) model.getValueAt(row, 4),
                        (int) model.getValueAt(row, 5)
                );

                EditorPerson editor = new EditorPerson(this, p);
                editor.setVisible(true);

                if (editor.isConfirmed()) {
                    PersonInfo updated = editor.getPersonInfo();
                    model.setValueAt(updated.id(), row, 0);
                    model.setValueAt(updated.name(), row, 1);
                    model.setValueAt(updated.surname(), row, 2);
                    model.setValueAt(updated.address(), row, 3);
                    model.setValueAt(updated.phone(), row, 4);
                    model.setValueAt(updated.age(), row, 5);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Select a person to edit.");
            }
        });

        // Action: Delete
        btnDelete.addActionListener(_ -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                PersonInfo p = new PersonInfo(
                        (int) model.getValueAt(row, 0),
                        (String) model.getValueAt(row, 1),
                        (String) model.getValueAt(row, 2),
                        (String) model.getValueAt(row,3),
                        (String) model.getValueAt(row, 4),
                        (int) model.getValueAt(row, 5)
                );
                String message = "Do you want to delete: " + p.name() + " " + p.surname() + "?";
                int response = JOptionPane.showConfirmDialog(
                        this,
                        message,
                        "Delete Confirmation",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );
                if (response == JOptionPane.YES_OPTION) {
                    PersonFactory.deletePerson(p.id());
                    model.removeRow(row);
                }

            } else {
                JOptionPane.showMessageDialog(this, "Select a person to delete.");
            }
        });

        bottomPanel.add(btnNew);
        bottomPanel.add(btnEdit);
        bottomPanel.add(btnDelete);
        add(bottomPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);

    }
}