import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentRegistration extends JFrame implements ActionListener {
    JTextField nameField, ageField;
    JRadioButton maleBtn, femaleBtn;
    JComboBox<String> courseBox;
    JButton submitBtn, clearBtn;

    public StudentRegistration() {
        setTitle("Student Registration Form");
        setSize(400, 300);
        setLayout(new GridLayout(6, 2, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Components
        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();

        JLabel ageLabel = new JLabel("Age:");
        ageField = new JTextField();

        JLabel genderLabel = new JLabel("Gender:");
        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(maleBtn);
        bg.add(femaleBtn);

        JLabel courseLabel = new JLabel("Course:");
        String[] courses = { "CSE", "ECE", "EEE", "IT", "MECH", "CIVIL" };
        courseBox = new JComboBox<>(courses);

        submitBtn = new JButton("Submit");
        clearBtn = new JButton("Clear");
        submitBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        add(nameLabel);
        add(nameField);

        add(ageLabel);
        add(ageField);

        add(genderLabel);
        JPanel genderPanel = new JPanel();
        genderPanel.add(maleBtn);
        genderPanel.add(femaleBtn);
        add(genderPanel);

        add(courseLabel);
        add(courseBox);

        add(submitBtn);
        add(clearBtn);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitBtn) {
            String name = nameField.getText();
            String age = ageField.getText();
            String gender = maleBtn.isSelected() ? "Male" : femaleBtn.isSelected() ? "Female" : "Not Selected";
            String course = (String) courseBox.getSelectedItem();

            JOptionPane.showMessageDialog(this,
                    "Registration Successful!\n" +
                            "Name: " + name + "\n" +
                            "Age: " + age + "\n" +
                            "Gender: " + gender + "\n" +
                            "Course: " + course);
        } else if (e.getSource() == clearBtn) {
            nameField.setText("");
            ageField.setText("");
            maleBtn.setSelected(false);
            femaleBtn.setSelected(false);
            courseBox.setSelectedIndex(0);
        }
    }

    public static void main(String[] args) {
        new StudentRegistration();
    }
}
