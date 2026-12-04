package housing.view;

import housing.controller.ApplicationController;
import housing.model.HousingApplication;
import housing.api.IncomeApiService;

import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {

    private JTextField nameField;
    private JTextField incomeField;
    private JTextField householdField;

    private JCheckBox propertyCheckBox;
    private JComboBox<String> schemeComboBox;

    private JButton evaluateButton;
    private JButton incomeButton;
    private JButton rankingButton;

    private JTextArea resultArea;

    private ApplicationController controller;

    public MainView() {

        controller = new ApplicationController();

        setTitle("Affordable Housing Application Tracker");

        setSize(700, 450);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,20,20,20
                )
        );

        panel.setLayout(
                new BorderLayout(10,10)
        );

        JPanel formPanel =
                new JPanel(
                        new GridLayout(
                                5,2,10,10
                        )
                );

        formPanel.add(
                new JLabel("Applicant Name:")
        );

        nameField = new JTextField();

        formPanel.add(nameField);

        formPanel.add(
                new JLabel("Monthly Income:")
        );

        incomeField = new JTextField();

        formPanel.add(incomeField);

        formPanel.add(
                new JLabel("Household Size:")
        );

        householdField = new JTextField();

        formPanel.add(householdField);

        formPanel.add(
                new JLabel("Owns Property:")
        );

        propertyCheckBox =
                new JCheckBox("Yes");

        formPanel.add(propertyCheckBox);

        formPanel.add(
                new JLabel("Housing Scheme:")
        );

        schemeComboBox =
                new JComboBox<>(
                        new String[]{
                                "PPR Klang",
                                "RMR Klang"
                        }
                );

        formPanel.add(schemeComboBox);

        panel.add(
                formPanel,
                BorderLayout.NORTH
        );

        resultArea =
                new JTextArea(8,20);

        resultArea.setEditable(false);

        resultArea.setLineWrap(true);

        resultArea.setWrapStyleWord(true);

        panel.add(
                new JScrollPane(resultArea),
                BorderLayout.CENTER
        );

        evaluateButton =
                new JButton(
                        "Evaluate Application"
                );
        incomeButton =
                new JButton(
                        "Load Income Statistics"
                );
        rankingButton =
                new JButton(
                        "View Applicant Rankings"
                );

        evaluateButton.addActionListener(
                e -> evaluateApplication()
        );
        incomeButton.addActionListener(
                e -> loadIncomeStatistics()
        );
        rankingButton.addActionListener(
                e -> viewRankings()
        );

        JPanel buttonPanel =
                new JPanel();

        buttonPanel.add(
                evaluateButton
        );
        buttonPanel.add(
                incomeButton
        );
        buttonPanel.add(
                rankingButton
        );

        add(panel, BorderLayout.CENTER);

        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void evaluateApplication() {

        try {

            String name =
                    nameField.getText();

            double income =
                    Double.parseDouble(
                            incomeField.getText()
                    );

            int householdSize =
                    Integer.parseInt(
                            householdField.getText()
                    );

            boolean ownsProperty =
                    propertyCheckBox.isSelected();

            String selectedScheme =
                    (String) schemeComboBox.getSelectedItem();

            HousingApplication application =
                    controller.evaluateApplication(
                            name,
                            income,
                            householdSize,
                            ownsProperty,
                            selectedScheme
                    );

            resultArea.setText(
                    "Application ID: "
                            + controller.getLatestApplicationId()

                            + "\n\nApplicant: "
                            + name

                            + "\n\nScheme: "
                            + selectedScheme

                            + "\n\nEligibility: "
                            + application.getEligibility()

                            + "\n\nPriority Score: "
                            + controller.getLatestPriorityScore()

                            + "\n\nStatus: "
                            + application.getStatus()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Your application status has been updated."
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter correct values."
            );
        }

    }

    private void loadIncomeStatistics() {

        IncomeApiService api =
                new IncomeApiService();

        String data =
                api.getIncomeData();

        resultArea.setText(data);
    }

    private void viewRankings() {

        resultArea.setText(
                controller.getApplicantRankings()
        );
    }

}