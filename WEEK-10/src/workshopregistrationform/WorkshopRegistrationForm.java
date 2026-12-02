
package workshopregistrationform;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class WorkshopRegistrationForm {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Workshop Registration");
        frame.setSize(420, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(0, 2, 10, 10));

        JTextField nameField = new JTextField();
        String[] workshops = {"Robotics - 150 TL", "Design - 100 TL", "Coding - 120 TL"};
        JComboBox<String> workshopBox = new JComboBox<>(workshops);
        workshopBox.setSelectedIndex(-1);

        JRadioButton morningBtn = new JRadioButton("Morning");
        JRadioButton afternoonBtn = new JRadioButton("Afternoon");
        ButtonGroup sessionGroup = new ButtonGroup();
        sessionGroup.add(morningBtn);
        sessionGroup.add(afternoonBtn);

        JCheckBox kitCheck = new JCheckBox("Materials kit (+30 TL)");
        JLabel feeLabel = new JLabel("0 TL");
        JLabel warningLabel = new JLabel("");
        warningLabel.setForeground(Color.RED);

        JTextArea summaryArea = new JTextArea(5, 20);
        summaryArea.setEditable(false);

        JButton confirmBtn = new JButton("Confirm");
        JButton clearBtn = new JButton("Clear");

        frame.add(new JLabel("Participant name:"));
        frame.add(nameField);

        frame.add(new JLabel("Workshop:"));
        frame.add(workshopBox);

        frame.add(new JLabel("Session:"));
        JPanel sessionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sessionPanel.add(morningBtn);
        sessionPanel.add(afternoonBtn);
        frame.add(sessionPanel);

        frame.add(new JLabel("Optional materials:"));
        frame.add(kitCheck);

        frame.add(new JLabel("Total fee:"));
        frame.add(feeLabel);

        frame.add(confirmBtn);
        frame.add(clearBtn);

        frame.add(new JLabel("Warning:"));
        frame.add(warningLabel);

        frame.add(new JLabel("Registration summary:"));
        frame.add(new JScrollPane(summaryArea));

        int[] prices = {150, 100, 120};
        ActionListener updateFee = e -> {
            int idx = workshopBox.getSelectedIndex();
            if (idx == -1) {
                feeLabel.setText("0 TL");
            } else {
                int total = prices[idx] + (kitCheck.isSelected() ? 30 : 0);
                feeLabel.setText(total + " TL");
            }
        };
        workshopBox.addActionListener(updateFee);
        kitCheck.addActionListener(updateFee);

        confirmBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            int idx = workshopBox.getSelectedIndex();

            if (name.isEmpty()) {
                warningLabel.setText("Enter participant name.");
                return;
            }
            if (idx == -1) {
                warningLabel.setText("Select a workshop.");
                return;
            }
            if (!morningBtn.isSelected() && !afternoonBtn.isSelected()) {
                warningLabel.setText("Select a session.");
                return;
            }

            warningLabel.setText("");
            String[] names = {"Robotics", "Design", "Coding"};
            String session = morningBtn.isSelected() ? "Morning" : "Afternoon";
            String kit = kitCheck.isSelected() ? "Yes" : "No";
            int total = prices[idx] + (kitCheck.isSelected() ? 30 : 0);

            summaryArea.setText(
                "Name: " + name + "\n" +
                "Workshop: " + names[idx] + "\n" +
                "Session: " + session + "\n" +
                "Materials kit: " + kit + "\n" +
                "Total fee: " + total + " TL"
            );
        });

        clearBtn.addActionListener(e -> {
            nameField.setText("");
            workshopBox.setSelectedIndex(-1);
            sessionGroup.clearSelection();
            kitCheck.setSelected(false);
            feeLabel.setText("0 TL");
            warningLabel.setText("");
            summaryArea.setText("");
        });

        frame.setVisible(true);
    }
}
