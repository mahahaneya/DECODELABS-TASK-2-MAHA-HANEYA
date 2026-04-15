import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

public class StudentGradeCalculatorPro extends JFrame {

    JTextField nameField, subjectsField;
    JTextArea resultArea;
    JButton calculateBtn, saveBtn, chartBtn;

    double[] marks;
    double total, percentage;
    String grade;

    public StudentGradeCalculatorPro() {
        setTitle("🎓 Student Grade Calculator Pro");
        setSize(500, 550);
        setLayout(new BorderLayout());

        // ===== TOP PANEL =====
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(3, 2, 10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        topPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        topPanel.add(nameField);

        topPanel.add(new JLabel("Number of Subjects:"));
        subjectsField = new JTextField();
        topPanel.add(subjectsField);

        calculateBtn = new JButton("Calculate");
        topPanel.add(calculateBtn);

        chartBtn = new JButton("Show Chart");
        topPanel.add(chartBtn);

        add(topPanel, BorderLayout.NORTH);

        // ===== CENTER =====
        resultArea = new JTextArea();
        resultArea.setFont(new Font("Arial", Font.BOLD, 14));
        resultArea.setBackground(new Color(240, 248, 255));
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        // ===== BOTTOM =====
        saveBtn = new JButton("Save as PDF");
        add(saveBtn, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        calculateBtn.addActionListener(e -> calculate());
        saveBtn.addActionListener(e -> savePDF());
        chartBtn.addActionListener(e -> showChart());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // ===== CALCULATION =====
    void calculate() {
        try {
            String name = nameField.getText();
            int subjects = Integer.parseInt(subjectsField.getText());

            marks = new double[subjects];
            total = 0;

            for (int i = 0; i < subjects; i++) {
                String input = JOptionPane.showInputDialog("Enter marks for subject " + (i + 1));
                marks[i] = Double.parseDouble(input);
                total += marks[i];
            }

            percentage = total / subjects;
            grade = getGrade(percentage);

            resultArea.setText(
                    "🎓 Student Result\n\n" +
                    "Name: " + name +
                    "\nTotal Marks: " + total +
                    "\nPercentage: " + percentage + "%" +
                    "\nGrade: " + grade
            );

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
    }

    // ===== GRADE LOGIC =====
    String getGrade(double p) {
        if (p >= 90) return "A+";
        else if (p >= 80) return "A";
        else if (p >= 70) return "B";
        else if (p >= 60) return "C";
        else if (p >= 50) return "D";
        else return "F";
    }

    // ===== SAVE PDF (TEXT FILE AS PDF STYLE) =====
    void savePDF() {
        try {
            FileWriter writer = new FileWriter("StudentResult.pdf");
            writer.write(resultArea.getText());
            writer.close();

            JOptionPane.showMessageDialog(this, "Saved as PDF!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file!");
        }
    }

    // ===== CHART WINDOW =====
    void showChart() {
        JFrame chartFrame = new JFrame("Marks Chart");
        chartFrame.setSize(400, 400);

        chartFrame.add(new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (marks == null) return;

                int width = 40;
                int gap = 20;

                for (int i = 0; i < marks.length; i++) {
                    int height = (int) (marks[i] * 2); // scale

                    g.setColor(new Color(100, 149, 237));
                    g.fillRect(50 + i * (width + gap), 300 - height, width, height);

                    g.setColor(Color.BLACK);
                    g.drawString("S" + (i + 1), 55 + i * (width + gap), 320);
                }
            }
        });

        chartFrame.setVisible(true);
    }

    public static void main(String[] args) {
        new StudentGradeCalculatorPro();
    }
}