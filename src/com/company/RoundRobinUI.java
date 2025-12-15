package com.company;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class RoundRobinUI extends JFrame {
    private JTextField processesField;
    private JTextField timeSliceField;
    private JTextArea burstTimesArea;
    private JTextArea resultArea;
    private JPanel ganttChartPanel;
    private JButton calculateButton;
    private JButton animateButton;
    private JButton clearButton;
    
    private List<Integer> burstTimes;
    private List<Integer> turnTimes;
    private List<Integer> waitTimes;
    private List<String> ganttChartData;
    
    public RoundRobinUI() {
        setTitle("Round Robin CPU Scheduling Visualizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            // Use default look and feel if Nimbus is not available
        }
        
        initComponents();
        layoutComponents();
        
        burstTimes = new ArrayList<>();
        turnTimes = new ArrayList<>();
        waitTimes = new ArrayList<>();
        ganttChartData = new ArrayList<>();
    }
    
    private void initComponents() {
        // Modern text field styling
        processesField = createStyledTextField();
        timeSliceField = createStyledTextField();
        
        burstTimesArea = new JTextArea(5, 15);
        burstTimesArea.setLineWrap(true);
        burstTimesArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        burstTimesArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        
        resultArea = new JTextArea(10, 30);
        resultArea.setEditable(false);
        
        ganttChartPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawGanttChart(g);
            }
        };
        ganttChartPanel.setPreferredSize(new Dimension(800, 200));
        ganttChartPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        ganttChartPanel.setBackground(Color.WHITE);
        
        // Modern button styling
        calculateButton = createStyledButton("Calculate", new Color(76, 175, 80));
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateRoundRobin();
            }
        });
        
        animateButton = createStyledButton("Animate", new Color(33, 150, 243));
        animateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                animateProcesses();
            }
        });
        
        clearButton = createStyledButton("Clear", new Color(244, 67, 54));
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
    }
    
    private void layoutComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Modern input panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 15));
        inputPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(66, 133, 244), 2), 
            "Input Parameters", 
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
            javax.swing.border.TitledBorder.DEFAULT_POSITION, 
            new Font("Segoe UI", Font.BOLD, 12), 
            new Color(66, 133, 244)
        ));
        inputPanel.setBackground(new Color(250, 250, 250));
        
        inputPanel.add(new JLabel("Number of Processes:"));
        inputPanel.add(processesField);
        inputPanel.add(new JLabel("Time Slice (Quantum):"));
        inputPanel.add(timeSliceField);
        inputPanel.add(new JLabel("Burst Times (comma separated):"));
        inputPanel.add(new JScrollPane(burstTimesArea));
        
        // Modern button panel with gradient background
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(calculateButton);
        buttonPanel.add(animateButton);
        buttonPanel.add(clearButton);
        
        // Modern results panel
        JPanel resultsPanel = new JPanel(new BorderLayout());
        resultsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(76, 175, 80), 2), 
            "Results", 
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
            javax.swing.border.TitledBorder.DEFAULT_POSITION, 
            new Font("Segoe UI", Font.BOLD, 12), 
            new Color(76, 175, 80)
        ));
        resultsPanel.setBackground(new Color(250, 250, 250));
        
        // Style the result area
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        resultArea.setBackground(new Color(245, 245, 245));
        resultArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        resultsPanel.add(new JScrollPane(resultArea), BorderLayout.CENTER);
        
        // Modern Gantt chart panel
        JPanel ganttPanel = new JPanel(new BorderLayout());
        ganttPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(255, 152, 0), 2), 
            "Gantt Chart", 
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
            javax.swing.border.TitledBorder.DEFAULT_POSITION, 
            new Font("Segoe UI", Font.BOLD, 12), 
            new Color(255, 152, 0)
        ));
        ganttPanel.setBackground(new Color(250, 250, 250));
        ganttPanel.add(ganttChartPanel, BorderLayout.CENTER);
        
        // Main layout
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(resultsPanel, BorderLayout.SOUTH);
        
        // Split pane for results and gantt chart
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, resultsPanel, ganttPanel);
        splitPane.setDividerLocation(300);
        
        mainPanel.add(splitPane, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void calculateRoundRobin() {
        try {
            int noProcesses = Integer.parseInt(processesField.getText());
            int timeSlice = Integer.parseInt(timeSliceField.getText());
            
            // Parse burst times
            String[] burstTimeStrs = burstTimesArea.getText().split(",");
            if (burstTimeStrs.length != noProcesses) {
                JOptionPane.showMessageDialog(this, "Number of burst times must match number of processes!");
                return;
            }
            
            burstTimes.clear();
            for (String bt : burstTimeStrs) {
                burstTimes.add(Integer.parseInt(bt.trim()));
            }
            
            // Calculate using the algorithm
            int[] btArray = new int[noProcesses];
            int[] wtArray = new int[noProcesses];
            int[] ttArray = new int[noProcesses];
            int[] ctArray = new int[noProcesses];
            
            for (int i = 0; i < noProcesses; i++) {
                btArray[i] = burstTimes.get(i);
                ctArray[i] = btArray[i];
            }
            
            float avgWaitTime = 0, avgTurnTime = 0, temp = 0;
            int max = btArray[0];
            
            for (int i = 1; i < noProcesses; i++) {
                if (max < btArray[i]) max = btArray[i];
            }
            
            ganttChartData.clear();
            
            for (int j = 0; j < (max / timeSlice) + 1; j++) {
                for (int i = 0; i < noProcesses; i++) {
                    if (btArray[i] != 0) {
                        if (btArray[i] <= timeSlice) {
                            ttArray[i] = (int) temp + btArray[i];
                            ganttChartData.add("P" + (i + 1) + "(" + (int) temp + "-" + ttArray[i] + ")");
                            temp = temp + btArray[i];
                            btArray[i] = 0;
                        } else {
                            ganttChartData.add("P" + (i + 1) + "(" + (int) temp + "-" + ((int) temp + timeSlice) + ")");
                            btArray[i] = btArray[i] - timeSlice;
                            temp = temp + timeSlice;
                        }
                    }
                }
            }
            
            for (int i = 0; i < noProcesses; i++) {
                wtArray[i] = ttArray[i] - ctArray[i];
                avgTurnTime += ttArray[i];
                avgWaitTime += wtArray[i];
            }
            
            // Display results
            StringBuilder result = new StringBuilder();
            result.append("Average Turnaround Time: ").append(String.format("%.2f", avgTurnTime / noProcesses)).append("\n");
            result.append("Average Waiting Time: ").append(String.format("%.2f", avgWaitTime / noProcesses)).append("\n\n");
            result.append("PROCESS\tBURST TIME\tWAITING TIME\tTURNAROUND TIME\n");
            
            for (int i = 0; i < noProcesses; i++) {
                result.append(String.format("P%d\t\t%d\t\t%d\t\t%d\n", 
                    i + 1, ctArray[i], wtArray[i], ttArray[i]));
            }
            
            result.append("\nGantt Chart Sequence: ").append(String.join(" -> ", ganttChartData));
            
            resultArea.setText(result.toString());
            ganttChartPanel.repaint();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    private void drawGanttChart(Graphics g) {
        if (ganttChartData.isEmpty()) return;
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int width = ganttChartPanel.getWidth() - 20;
        int height = ganttChartPanel.getHeight() - 40;
        int x = 10;
        int y = 30;
        
        // Draw timeline
        g2d.setColor(Color.BLACK);
        g2d.drawLine(10, y + height / 2, width + 10, y + height / 2);
        
        // Draw process blocks
        Color[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE, Color.MAGENTA, 
                         Color.CYAN, Color.PINK, Color.YELLOW, Color.GRAY};
        
        int totalTime = 0;
        for (String process : ganttChartData) {
            String[] parts = process.split("[()\\-]");
            int start = Integer.parseInt(parts[1]);
            int end = Integer.parseInt(parts[2]);
            int duration = end - start;
            
            int processNum = Integer.parseInt(parts[0].substring(1)) - 1;
            Color color = colors[processNum % colors.length];
            
            g2d.setColor(color);
            g2d.fillRect(x + start * (width / (totalTime + duration)), y, 
                        duration * (width / (totalTime + duration)), height / 2);
            
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x + start * (width / (totalTime + duration)), y, 
                        duration * (width / (totalTime + duration)), height / 2);
            
            // Draw process label
            g2d.drawString(parts[0], x + start * (width / (totalTime + duration)) + 5, y + height / 4);
            
            // Draw time markers
            g2d.drawString(String.valueOf(start), x + start * (width / (totalTime + duration)), y + height + 15);
            if (process.equals(ganttChartData.get(ganttChartData.size() - 1))) {
                g2d.drawString(String.valueOf(end), x + end * (width / (totalTime + duration)), y + height + 15);
            }
            
            totalTime = end;
        }
    }
    
    private void animateProcesses() {
        if (ganttChartData.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please calculate first!");
            return;
        }
        
        Timer timer = new Timer(1000, new ActionListener() {
            int currentStep = 0;
            
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currentStep < ganttChartData.size()) {
                    String currentProcess = ganttChartData.get(currentStep);
                    resultArea.append("\nExecuting: " + currentProcess);
                    currentStep++;
                } else {
                    ((Timer) e.getSource()).stop();
                    resultArea.append("\n\nAnimation completed!");
                }
            }
        });
        
        timer.start();
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker(), 2),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effects
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private JTextField createStyledTextField() {
        JTextField field = new JTextField(10);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        field.setBackground(Color.WHITE);
        return field;
    }
    
    private void clearFields() {
        processesField.setText("");
        timeSliceField.setText("");
        burstTimesArea.setText("");
        resultArea.setText("");
        ganttChartData.clear();
        ganttChartPanel.repaint();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new RoundRobinUI().setVisible(true);
            }
        });
    }
}