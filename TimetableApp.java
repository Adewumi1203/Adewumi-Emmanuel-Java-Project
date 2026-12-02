
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.List;

public class TimetableApp extends JFrame {

    DefaultTableModel model;
    JTable table;
    JComboBox<String> daySelector;

    String[] days = {
        "Monday", "Tuesday", "Wednesday",
        "Thursday", "Friday"
    };

    String[][] courses = {
        {"COS 201", "Computer Programming", "Dr. Jerry", "OLD NH"},
        {"IFT 307", "Ethics and Legal Issues", "Mr. Faluyi", "NEW NH"},
        {"ICT 305", "Data Communication", "Mr Seyi", "NEW NH"},
        {"CSC 309", "Artificial Intelligence", "Dr. Nathaniel", "NEW NH"},
        {"BU-IFT 323", "Database Programming", "Dr. Izang", "SAT"},
        {"GST 201", "Entrepreneurship", "Mr. John", "Amphitheatre"},
        {"ITGY 315", "Penetration Hacking", "Dr. OGU", "NEW NH"},
        {"IFT 310", "Mobile Application Dev", "Mr. Idowu", "NEW NH"},
        {"IFT 301", "Web Application Dev", "Mr. Idowu", "NEW NH"},
        {"IFT 205", "Web Technology", "Dr. Michael", "Lab 1"},
        {"BU-COS 325", "Introduction To Machine Learning", "Mr. Clarkson", "OLD NH"},
        {"BU-GST 317", "Fundamentals Of Christian Faith", "Mr. Adeoti", "LT3"}
    };

    ArrayList<String[]> allSchedules = new ArrayList<>();

    public TimetableApp() {

        setTitle("Babcock University Timetable Scheduling System");
        setSize(1100, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel heading = new JLabel(
            "COURSE, VENUE AND LECTURER TIMETABLE",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 21));
        heading.setForeground(new Color(25, 55, 100));

        daySelector = new JComboBox<>(days);
        daySelector.addActionListener(e -> displayDay());

        String[] columns = {
            "Course Code",
            "Course Title",
            "Lecturer",
            "Venue",
            "Start Time",
            "End Time"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(new Font("Arial", Font.PLAIN, 13));

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        JButton addButton = new JButton("Add Course");
        JButton deleteButton = new JButton("Delete Course");
        JButton excelButton = new JButton("Export to Excel");
        JButton pdfButton = new JButton("Export to PDF");

        addButton.addActionListener(e -> addCourse());
        deleteButton.addActionListener(e -> deleteCourse());
        excelButton.addActionListener(e -> exportExcel());
        pdfButton.addActionListener(e -> exportPDF());

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(heading, BorderLayout.NORTH);

        JPanel selectorPanel = new JPanel();

        selectorPanel.add(new JLabel("Select Day:"));
        selectorPanel.add(daySelector);

        topPanel.add(selectorPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(excelButton);
        buttonPanel.add(pdfButton);

        JLabel note = new JLabel(
            "Monday - Thursday: 7:00 AM - 6:00 PM"
            + " | Friday: 7:00 AM - 1:00 PM",
            JLabel.CENTER
        );

        note.setBorder(
            BorderFactory.createEmptyBorder(10, 5, 10, 5)
        );

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.add(note, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        loadTimetable();
        displayDay();
    }

    // Distribute courses across all five days
    void loadTimetable() {

        allSchedules.clear();

        int[] dailyCount = new int[5];

        for (int i = 0; i < courses.length; i++) {

            String[] course = courses[i];

            // Distribute courses Monday through Friday
            int dayIndex = i % 5;

            int startHour = 7 + dailyCount[dayIndex];

            int dailyLimit = (dayIndex == 4) ? 13 : 18;

            if (startHour + 1 > dailyLimit) {
                System.out.println(
                    "No available slot for " + course[0]
                );
                continue;
            }

            allSchedules.add(new String[]{
                course[0],
                course[1],
                course[2],
                course[3],
                days[dayIndex],
                formatTime(startHour),
                formatTime(startHour + 1)
            });

            dailyCount[dayIndex]++;
        }
    }

    // Display only the selected day's timetable
    void displayDay() {

        model.setRowCount(0);

        String selectedDay =
            daySelector.getSelectedItem().toString();

        ArrayList<String[]> dailySchedules = new ArrayList<>();

        for (String[] entry : allSchedules) {

            if (entry[4].equals(selectedDay)) {
                dailySchedules.add(entry);
            }
        }

        dailySchedules.sort(
            Comparator.comparingInt(entry -> getHour(entry[5]))
        );

        for (String[] entry : dailySchedules) {

            model.addRow(new Object[]{
                entry[0],
                entry[1],
                entry[2],
                entry[3],
                entry[5],
                entry[6]
            });
        }
    }

    String formatTime(int hour) {

        String period = hour >= 12 ? "PM" : "AM";

        int displayHour = hour % 12;

        if (displayHour == 0) {
            displayHour = 12;
        }

        return displayHour + ":00 " + period;
    }

    int getHour(String time) {

        String[] parts = time.split(":");

        int hour = Integer.parseInt(parts[0]);

        if (time.contains("PM") && hour != 12) {
            hour += 12;
        }

        if (time.contains("AM") && hour == 12) {
            hour = 0;
        }

        return hour;
    }

    // Add a new course to the selected day
    void addCourse() {

        JTextField code = new JTextField();
        JTextField title = new JTextField();
        JTextField lecturer = new JTextField();
        JTextField venue = new JTextField();

        String selectedDay =
            daySelector.getSelectedItem().toString();

        int dailyLimit =
            selectedDay.equals("Friday") ? 13 : 18;

        String[] startOptions = new String[dailyLimit - 7];

        for (int i = 0; i < startOptions.length; i++) {
            startOptions[i] = formatTime(7 + i);
        }

        String[] endOptions = new String[dailyLimit - 7];

        for (int i = 0; i < endOptions.length; i++) {
            endOptions[i] = formatTime(8 + i);
        }

        JComboBox<String> startTime =
            new JComboBox<>(startOptions);

        JComboBox<String> endTime =
            new JComboBox<>(endOptions);

        Object[] fields = {
            "Course Code:", code,
            "Course Title:", title,
            "Lecturer:", lecturer,
            "Venue:", venue,
            "Day:", new JLabel(selectedDay),
            "Start Time:", startTime,
            "End Time:", endTime
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Add New Course",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        if (code.getText().trim().isEmpty()
            || title.getText().trim().isEmpty()
            || lecturer.getText().trim().isEmpty()
            || venue.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill in all fields."
            );

            return;
        }

        String start = startTime.getSelectedItem().toString();
        String end = endTime.getSelectedItem().toString();

        if (getHour(end) <= getHour(start)) {

            JOptionPane.showMessageDialog(
                this, "End time must be after start time."
            );

            return;
        }

        for (String[] entry : allSchedules) {

            if (entry[4].equals(selectedDay)
                && overlaps(start, end, entry[5], entry[6])) {

                if (entry[2].equalsIgnoreCase(
                        lecturer.getText().trim())
                    || entry[3].equalsIgnoreCase(
                        venue.getText().trim())) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Lecturer or venue is already occupied."
                    );

                    return;
                }
            }
        }

        allSchedules.add(new String[]{
            code.getText().trim(),
            title.getText().trim(),
            lecturer.getText().trim(),
            venue.getText().trim(),
            selectedDay,
            start,
            end
        });

        displayDay();

        JOptionPane.showMessageDialog(
            this, "Course added successfully!"
        );
    }

    boolean overlaps(
        String start1, String end1,
        String start2, String end2
    ) {

        return getHour(start1) < getHour(end2)
            && getHour(start2) < getHour(end1);
    }

    // Delete a selected course
    void deleteCourse() {

        int selected = table.getSelectedRow();

        if (selected == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a course first."
            );

            return;
        }

        String code =
            model.getValueAt(selected, 0).toString();

        String day =
            daySelector.getSelectedItem().toString();

        allSchedules.removeIf(entry ->
            entry[0].equals(code) && entry[4].equals(day)
        );

        displayDay();
    }

    // Export selected day to Excel-compatible CSV
    void exportExcel() {

        JFileChooser chooser = new JFileChooser();

        chooser.setSelectedFile(
            new File(
                daySelector.getSelectedItem() + "_Timetable.csv"
            )
        );

        if (chooser.showSaveDialog(this)
            != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try (PrintWriter writer = new PrintWriter(
            new OutputStreamWriter(
                new FileOutputStream(chooser.getSelectedFile()),
                StandardCharsets.UTF_8
            ))) {

            writer.write('\uFEFF');

            for (int col = 0; col < model.getColumnCount(); col++) {

                if (col > 0) writer.print(",");

                writer.print(csv(model.getColumnName(col)));
            }

            writer.println();

            for (int row = 0; row < model.getRowCount(); row++) {

                for (int col = 0; col < model.getColumnCount(); col++) {

                    if (col > 0) writer.print(",");

                    writer.print(csv(
                        String.valueOf(model.getValueAt(row, col))
                    ));
                }

                writer.println();
            }

            JOptionPane.showMessageDialog(
                this, "Timetable exported successfully!"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this, "Export error: " + e.getMessage()
            );
        }
    }

    String csv(String value) {

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    // Print selected day or save using Microsoft Print to PDF
    void exportPDF() {

        try {

            table.print(
                JTable.PrintMode.FIT_WIDTH,
                new java.text.MessageFormat(
                    daySelector.getSelectedItem() + " Timetable"
                ),
                new java.text.MessageFormat("Page {0}")
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this, "Printing error: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TimetableApp().setVisible(true);
        });
    }
}
