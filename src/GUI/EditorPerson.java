package GUI;

import Factory.PersonFactory;
import DTO.PersonInfo;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.net.MalformedURLException;

public class EditorPerson extends JDialog {
    private final JTextField txtName = new JTextField(15);
    private final JTextField txtSurname = new JTextField(15);
    private final JTextField txtAddress = new JTextField(15);
    private final JTextField txtPhone = new JTextField(15);
    private final JTextField txtAge = new JTextField(15);
    private boolean confirmed = false;
    private PersonInfo personInfo;

    public EditorPerson(Frame parent, PersonInfo p) {
        super(parent, "Person Editor", true);
        setLayout(new BorderLayout());

        // --- Toolbar ---
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        JButton btnSave = new JButton("Save", getIcon("icons/save.png"));
        JButton btnCancel = new JButton("Cancel", getIcon("icons/cancel.png"));
        toolBar.add(btnSave);
        toolBar.add(btnCancel);
        add(toolBar, BorderLayout.NORTH);

        // --- Form ---
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        formPanel.add(new JLabel("Name:"));     formPanel.add(txtName);
        formPanel.add(new JLabel("Surname:"));  formPanel.add(txtSurname);
        formPanel.add(new JLabel("Address:"));  formPanel.add(txtAddress);
        formPanel.add(new JLabel("Phone:"));    formPanel.add(txtPhone);
        formPanel.add(new JLabel("Age:"));      formPanel.add(txtAge);

        if (p != null) {
            txtName.setText(p.name());
            txtSurname.setText(p.surname());
            txtAddress.setText(p.address());
            txtPhone.setText(p.phone());
            txtAge.setText(String.valueOf(p.age()));
        }

        // --- Logic ---
        btnSave.addActionListener(_ -> {
            try {
                int age = Integer.parseInt(txtAge.getText());
                if (p == null) {
                    personInfo = PersonFactory.createPerson(txtName.getText(), txtSurname.getText(), txtAddress.getText(), txtPhone.getText(), age);
                } else {
                    personInfo = PersonFactory.editPerson(new PersonInfo(p.id(), txtName.getText(), txtSurname.getText(), txtAddress.getText(), txtPhone.getText(), age));
                }
                confirmed = true;
                setVisible(false);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for Age.");
            }
        });

        btnCancel.addActionListener(_ -> {
            confirmed = false;
            setVisible(false);
        });

        add(formPanel, BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(parent);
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

    public boolean isConfirmed() { return confirmed; }
    public PersonInfo getPersonInfo() { return personInfo; }
}