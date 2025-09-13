package project.smartparking.gui;

import project.smartparking.parking.ParkingManager;
import project.smartparking.parking.ParkingSlot;
import project.smartparking.model.Vehicle;
import project.smartparking.model.TwoWheeler;
import project.smartparking.model.FourWheeler;
import project.smartparking.model.HeavyVehicle;
import project.smartparking.exception.SlotNotFoundException;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class SmartParkingGUI extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private ParkingManager parkingManager;

    public SmartParkingGUI() {
        this.parkingManager = new ParkingManager();
        setTitle("Smart Parking System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(new WelcomePanel(), "Welcome");
        mainPanel.add(new DashboardPanel(), "Dashboard");
        mainPanel.add(new AvailableSlotsPanel(), "AvailableSlots");
        mainPanel.add(new ParkVehiclePanel(), "ParkVehicle");
        mainPanel.add(new VehicleExitPanel(), "VehicleExit");
        mainPanel.add(new ParkingStatusPanel(), "ParkingStatus");
        mainPanel.add(new BillingPanel(), "Billing");

        add(mainPanel);
        cardLayout.show(mainPanel, "Welcome");
        setVisible(true);
    }

    class WelcomePanel extends JPanel {
        public WelcomePanel() {
            setLayout(new BorderLayout());
            JLabel welcomeLabel = new JLabel("Welcome to Smart Parking System", SwingConstants.CENTER);
            welcomeLabel.setFont(new Font("Arial", Font.BOLD, 36));
            add(welcomeLabel, BorderLayout.NORTH);

            ImageIcon imageIcon = new ImageIcon("parking.jpg");
            JLabel imageLabel = new JLabel(imageIcon);
            add(imageLabel, BorderLayout.CENTER);

            JButton enterButton = new JButton("Enter");
            enterButton.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(enterButton);
            add(buttonPanel, BorderLayout.SOUTH);
        }
    }

    class DashboardPanel extends JPanel {
        public DashboardPanel() {
            setLayout(new GridLayout(4, 1, 20, 20));
            JButton availableSlotsButton = new JButton("Available Parking Slots");
            availableSlotsButton.setFont(new Font("Arial", Font.BOLD, 35));
            JButton parkVehicleButton = new JButton("Park Vehicle");
            parkVehicleButton.setFont(new Font("Arial", Font.BOLD, 35));
            JButton parkingStatusButton = new JButton("Parking Status");
            parkingStatusButton.setFont(new Font("Arial", Font.BOLD, 35));
            JButton vehicleExitButton = new JButton("Vehicle Exit");
            vehicleExitButton.setFont(new Font("Arial", Font.BOLD, 35));

            availableSlotsButton.addActionListener(e -> {
                ((AvailableSlotsPanel) mainPanel.getComponent(2)).refreshSlots();
                cardLayout.show(mainPanel, "AvailableSlots");
            });

            parkVehicleButton.addActionListener(e -> cardLayout.show(mainPanel, "ParkVehicle"));

            parkingStatusButton.addActionListener(e -> {
                ((ParkingStatusPanel) mainPanel.getComponent(5)).refreshStatus();
                cardLayout.show(mainPanel, "ParkingStatus");
            });

            vehicleExitButton.addActionListener(e -> cardLayout.show(mainPanel, "VehicleExit"));

            add(availableSlotsButton);
            add(parkVehicleButton);
            add(parkingStatusButton);
            add(vehicleExitButton);
        }
    }

    class AvailableSlotsPanel extends JPanel {
        private JPanel slotsPanel;

        public AvailableSlotsPanel() {
            setLayout(new BorderLayout());
            JLabel titleLabel = new JLabel("Available Parking Slots", SwingConstants.CENTER);
            titleLabel.setFont(new Font("Arial", Font.BOLD, 40));
            add(titleLabel, BorderLayout.NORTH);

            slotsPanel = new JPanel(new GridLayout(5, 5, 10, 10));
            add(slotsPanel, BorderLayout.CENTER);

            JButton backButton = new JButton("Back");
            backButton.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(backButton);
            add(buttonPanel, BorderLayout.SOUTH);
        }

        public void refreshSlots() {
            slotsPanel.removeAll();
            for (ParkingSlot slot : parkingManager.getSlots()) {
                JButton slotButton = new JButton(String.valueOf(slot.getSlotId()));
                if (slot.isOccupied()) {
                    slotButton.setBackground(Color.GRAY);
                } else {
                    slotButton.setBackground(Color.WHITE);
                }
                slotsPanel.add(slotButton);
            }
            slotsPanel.revalidate();
            slotsPanel.repaint();
        }
    }

    class ParkVehiclePanel extends JPanel {
        public ParkVehiclePanel() {
            setLayout(new GridLayout(5, 2, 10, 10));
            JLabel typeLabel = new JLabel("Vehicle Type:");
            typeLabel.setFont(new Font("Arial", Font.BOLD, 40));
            JComboBox<String> typeComboBox = new JComboBox<>(new String[]{"Two-Wheeler", "Four-Wheeler", "Heavy Vehicle"});
            JLabel numberLabel = new JLabel("Vehicle Number:");
            numberLabel.setFont(new Font("Arial", Font.BOLD, 30));
            JTextField numberField = new JTextField();
            JButton assignButton = new JButton("Assign Slot");
            assignButton.setFont(new Font("Arial", Font.BOLD, 30));
            JLabel resultLabel = new JLabel("");

            assignButton.addActionListener(e -> {
                String type = (String) typeComboBox.getSelectedItem();
                String number = numberField.getText().trim().toUpperCase();
                if (!number.matches("^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$")) {
                    resultLabel.setText(" Invalid vehicle number. Use format: TS09AP8900");
                    return;
                }

                Vehicle vehicle;
                switch (type) {
                    case "Two-Wheeler": vehicle = new TwoWheeler(number); break;
                    case "Four-Wheeler": vehicle = new FourWheeler(number); break;
                    case "Heavy Vehicle": vehicle = new HeavyVehicle(number); break;
                    default: resultLabel.setText("❌ Invalid type"); return;
                }

                try {
                    int slotId = parkingManager.assignSlot(type, vehicle);
                    resultLabel.setText("✅Assigned to Slot " + slotId + " at " + new SimpleDateFormat("HH:mm:ss\n").format(new Date())+"Please proceed to your slot. Thank you!");
                } catch (Exception ex) {
                    resultLabel.setText("❌ " + ex.getMessage());
                }
            });

            add(typeLabel);
            add(typeComboBox);
            add(numberLabel);
            add(numberField);
            add(new JLabel());
            add(assignButton);
            add(new JLabel());
            add(resultLabel);
            JButton backButton = new JButton("Back");
            backButton.setFont(new Font("Arial", Font.BOLD, 30));
            backButton.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));
            add(new JLabel());
            add(backButton);
        }
    }

    class VehicleExitPanel extends JPanel {
        public VehicleExitPanel() {
            setLayout(new GridLayout(4, 2, 10, 10));
            JLabel slotLabel = new JLabel("Slot ID:");
           slotLabel.setFont(new Font("Arial", Font.BOLD, 35));
            JTextField slotField = new JTextField();
            JButton exitButton = new JButton("Exit Vehicle");
            exitButton.setFont(new Font("Arial", Font.BOLD, 35));
            JLabel resultLabel = new JLabel("");

            exitButton.addActionListener(e -> {
                try {
                    int slotId = Integer.parseInt(slotField.getText().trim());
                    Vehicle vehicle = parkingManager.releaseSlot(slotId);
                    if (vehicle != null) {
                        long now = System.currentTimeMillis();
                        long hours = Math.max(1, (now - vehicle.getEntryTime()) / (1000 * 60 * 60));
                        int fare = vehicle.getFarePerHour() * (int) hours;
                        ((BillingPanel) mainPanel.getComponent(6)).setBill(vehicle.getRegistrationNumber(), vehicle.getEntryTime(), now, fare);
                        cardLayout.show(mainPanel, "Billing");
                    } else {
                        resultLabel.setText("❌ Invalid or empty slot.");
                    }
                } catch (Exception ex) {
                    resultLabel.setText("❌ Error: " + ex.getMessage());
                }
            });

            add(slotLabel);
            add(slotField);
            add(new JLabel());
            add(exitButton);
            add(new JLabel());
            add(resultLabel);
            JButton backButton = new JButton("Back");
           backButton.setFont(new Font("Arial", Font.BOLD, 25));
            backButton.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));
            add(new JLabel());
            add(backButton);
        }
    }

    class ParkingStatusPanel extends JPanel {
        private JPanel gridPanel;

        public ParkingStatusPanel() {
            setLayout(new BorderLayout());
            JLabel title = new JLabel("Parking Status", SwingConstants.CENTER);
            title.setFont(new Font("Arial", Font.BOLD, 20));
            add(title, BorderLayout.NORTH);

            gridPanel = new JPanel(new GridLayout(5, 5, 10, 10));
            add(gridPanel, BorderLayout.CENTER);

            JButton backButton = new JButton("Back to Dashboard");
            backButton.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));
            JPanel bottomPanel = new JPanel();
            bottomPanel.add(backButton);
            add(bottomPanel, BorderLayout.SOUTH);
        }

        public void refreshStatus() {
            gridPanel.removeAll();
            for (ParkingSlot slot : parkingManager.getSlots()) {
                JButton slotButton = new JButton("Slot " + slot.getSlotId());
                slotButton.setOpaque(true);
                slotButton.setForeground(Color.BLACK);
                if (slot.isOccupied()) {
                    slotButton.setBackground(Color.RED);
                } else {
                    slotButton.setBackground(Color.GREEN);
                }
                gridPanel.add(slotButton);
            }
            gridPanel.revalidate();
            gridPanel.repaint();
        }
    }

    class BillingPanel extends JPanel {
        private JTextArea billArea;

        public BillingPanel() {
            setLayout(new BorderLayout());
            JLabel titleLabel = new JLabel("Billing", SwingConstants.CENTER);
            titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
            add(titleLabel, BorderLayout.NORTH);

            billArea = new JTextArea();
            billArea.setEditable(false);
            add(new JScrollPane(billArea), BorderLayout.CENTER);

            JButton backButton = new JButton("Back to Dashboard");
            backButton.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(backButton);
            add(buttonPanel, BorderLayout.SOUTH);
        }

        public void setBill(String vehicleNumber, long entryTime, long exitTime, int fare) {
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
            billArea.setText("Smart Parking System\n\n");
            billArea.append("Vehicle Number: " + vehicleNumber + "\n");
            billArea.append("Entry Time: " + sdf.format(new Date(entryTime)) + "\n");
            billArea.append("Exit Time:  " + sdf.format(new Date(exitTime)) + "\n");
            billArea.append("Parking Fare: ₹" + fare + "\n");
            billArea.append("Thank you! Visit again.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SmartParkingGUI::new);
    }
}