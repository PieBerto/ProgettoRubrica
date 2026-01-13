package GUI;

import Factory.PersonFactory;
import DTO.PersonInfo;

import javax.swing.*;
import java.awt.*;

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

        // Layout: 4 rows for Name, Surname, Address, Age
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Name:"));     formPanel.add(txtName);
        formPanel.add(new JLabel("Surname:"));  formPanel.add(txtSurname);
        formPanel.add(new JLabel("Address:"));  formPanel.add(txtAddress);
        formPanel.add(new JLabel("Phone:"));  formPanel.add(txtPhone);
        formPanel.add(new JLabel("Age:"));      formPanel.add(txtAge);

        if (p != null) {
            txtName.setText(p.name());
            txtSurname.setText(p.surname());
            txtAddress.setText(p.address());
            txtPhone.setText(p.phone());
            txtAge.setText(String.valueOf(p.age()));
        }

        JPanel btnPanel = new JPanel();
        JButton btnSave = new JButton("Save");
        JButton btnCancel = new JButton("Cancel");

        btnSave.addActionListener(_ -> {
            if (validateAge()) {
                if(p == null){
                    personInfo = PersonFactory.createPerson(txtName.getText(),txtSurname.getText(),txtAddress.getText(),txtPhone.getText(),Integer.parseInt(txtAge.getText()));
                } else {
                    PersonInfo newPersonInfo = new PersonInfo(p.id(),txtName.getText(),txtSurname.getText(),txtAddress.getText(),txtPhone.getText(),Integer.parseInt(txtAge.getText()));
                    personInfo = PersonFactory.editPerson(newPersonInfo);
                }
                confirmed = true;
                setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for Age.");
            }
        });

        btnCancel.addActionListener(_ -> {
                confirmed = false;
                setVisible(false);
        });

        btnPanel.add(btnSave);
        btnPanel.add(btnCancel);

        add(formPanel, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(parent);
    }

    private boolean validateAge() {
        try {
            Integer.parseInt(txtAge.getText());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean isConfirmed() { return confirmed; }

    public PersonInfo getPersonInfo() {
        return personInfo;
    }
}