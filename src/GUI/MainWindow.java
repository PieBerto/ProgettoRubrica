package GUI;

import Factory.PersonFactory;
import DTO.PersonInfo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.net.MalformedURLException;
import java.util.List;

public class MainWindow extends JFrame {
    private final JTable table;
    private final DefaultTableModel model;

    public MainWindow() {
        setTitle("Person Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Toolbar Setup ---
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false); // Keeps the toolbar docked

        JButton btnNew = new JButton("New", getIcon("icons/add.png"));
        JButton btnEdit = new JButton("Edit", getIcon("icons/edit.png"));
        JButton btnDelete = new JButton("Delete", getIcon("icons/delete.png"));

        toolBar.add(btnNew);
        toolBar.add(btnEdit);
        toolBar.add(btnDelete);
        add(toolBar, BorderLayout.NORTH);

        // --- Table Setup ---
        String[] columns = {"ID", "Name", "Surname", "Address", "Phone", "Age"};
        model = new DefaultTableModel(columns, 0);
        List<PersonInfo> people = PersonFactory.getPeopleInfo();
        for (PersonInfo p : people) {
            model.addRow(new Object[]{p.id(), p.name(), p.surname(), p.address(), p.phone(), p.age()});
        }
        table = new JTable(model);
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Action Listeners ---
        btnNew.addActionListener(_ -> {
            EditorPerson editor = new EditorPerson(this, null);
            editor.setVisible(true);
            if (editor.isConfirmed()) {
                PersonInfo p = editor.getPersonInfo();
                model.addRow(new Object[]{p.id(), p.name(), p.surname(), p.address(), p.phone(), p.age()});
            }
        });

        btnEdit.addActionListener(_ -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                PersonInfo p = new PersonInfo(
                        (int) model.getValueAt(row, 0),
                        (String) model.getValueAt(row, 1),
                        (String) model.getValueAt(row, 2),
                        (String) model.getValueAt(row, 3),
                        (String) model.getValueAt(row, 4),
                        (int) model.getValueAt(row, 5)
                );
                EditorPerson editor = new EditorPerson(this, p);
                editor.setVisible(true);
                if (editor.isConfirmed()) {
                    PersonInfo updated = editor.getPersonInfo();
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

        btnDelete.addActionListener(_ -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int id = (int) model.getValueAt(row, 0);
                if (JOptionPane.showConfirmDialog(this, "Do you want to delete: "+model.getValueAt(row,1)+" "+model.getValueAt(row,2)+" ?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    PersonFactory.deletePerson(id);
                    model.removeRow(row);
                }
            }
        });

        setLocationRelativeTo(null);
    }

    private ImageIcon getIcon(String path) {
        File file = new File(path);
        try {
            java.net.URL imgURL = file.toURI().toURL();
            return new ImageIcon(imgURL);
        } catch (MalformedURLException e) {
            return null;
        }
    }
}