package taskmanager.api;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import reactor.core.scheduler.Schedulers;

/**
 * Swing graphical user interface for demonstrating the Smart Task Manager API.
 */
public class SmartTaskManagerFrame extends JFrame {

    private final TaskManager taskManager;
    private final JTable taskTable;
    private final DefaultTableModel tableModel;
    private final JButton checkWeatherButton;
    private final JLabel statusLabel;

    private final String[] columnNames = {"ID", "Description", "Weather Sensitive", "Status"};

    /**
     * Creates the main Swing frame and connects UI events to the API.
     *
     * @param taskManager the API facade used by the UI
     */
    public SmartTaskManagerFrame(TaskManager taskManager) {
        this.taskManager = taskManager;

        setTitle("Smart Task Manager - Group Project");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 500);
        setLocationRelativeTo(null);

        tableModel = new DefaultTableModel(columnNames, 0) {
            /**
             * Prevents direct editing of table cells.
             *
             * @param row selected row
             * @param column selected column
             * @return false because cells are display-only
             */
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        taskTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(taskTable);

        statusLabel = new JLabel(" System Ready");
        statusLabel.setBorder(BorderFactory.createEtchedBorder());

        JButton addButton = new JButton("Add Task");
        JButton editButton = new JButton("Edit Task");
        JButton deleteButton = new JButton("Delete Task");
        checkWeatherButton = new JButton("Check Weather Safety");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(checkWeatherButton);

        setLayout(new BorderLayout(10, 10));
        add(statusLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addTaskFromDialog());
        editButton.addActionListener(e -> editSelectedTask());
        deleteButton.addActionListener(e -> deleteSelectedTask());
        checkWeatherButton.addActionListener(e -> checkSelectedWeather());

        loadTasks();
    }

    /**
     * Loads tasks asynchronously and displays them in the table.
     */
    private void loadTasks() {
        taskManager.getTasks()
                .collectList()
                .subscribeOn(Schedulers.boundedElastic())
                .publishOn(Schedulers.fromExecutor(SwingUtilities::invokeLater))
                .subscribe(
                        this::populateTable,
                        err -> statusLabel.setText(" Error loading tasks: " + err.getMessage())
                );
    }

    /**
     * Populates the table with a list of tasks.
     *
     * @param tasks tasks to display
     */
    private void populateTable(List<Task> tasks) {
        tableModel.setRowCount(0);
        for (Task task : tasks) {
            tableModel.addRow(new Object[] {
                    task.id(),
                    task.description(),
                    task.isWeatherSensitive() ? "Yes" : "No",
                    "Pending"
            });
        }
    }

    /**
     * Displays an input dialog and adds a new task.
     */
    private void addTaskFromDialog() {
        JTextField idField = new JTextField();
        JTextField descriptionField = new JTextField();
        JCheckBox weatherSensitiveBox = new JCheckBox("Weather Sensitive");

        Object[] fields = {
                "ID:", idField,
                "Description:", descriptionField,
                weatherSensitiveBox
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Add Task", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String description = descriptionField.getText().trim();
                if (description.isEmpty()) {
                    throw new InvalidTaskException("Description cannot be empty.");
                }
                Task task = new Task(id, description, weatherSensitiveBox.isSelected());
                taskManager.addTask(task)
                        .subscribeOn(Schedulers.boundedElastic())
                        .publishOn(Schedulers.fromExecutor(SwingUtilities::invokeLater))
                        .subscribe(
                                unused -> {},
                                 err -> statusLabel.setText(" Error adding task: " + err.getMessage()),
                                 () -> {
                                    statusLabel.setText(" Task added: " + id);
                                    loadTasks();
                                }      
                        );

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Task", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Edits the currently selected task using an input dialog.
     */
    private void editSelectedTask() {
        int row = taskTable.getSelectedRow();
        if (row < 0) {
            statusLabel.setText(" Select a task to edit.");
            return;
        }

        int id = Integer.parseInt(String.valueOf(tableModel.getValueAt(row, 0)));
        JTextField descriptionField = new JTextField(String.valueOf(tableModel.getValueAt(row, 1)));
        JCheckBox weatherSensitiveBox = new JCheckBox(
                "Weather Sensitive",
                "Yes".equals(String.valueOf(tableModel.getValueAt(row, 2)))
        );

        Object[] fields = {
                "Description:", descriptionField,
                weatherSensitiveBox
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Edit Task", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String description = descriptionField.getText().trim();
            if (description.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Description cannot be empty.", "Invalid Task", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Task updatedTask = new Task(id, description, weatherSensitiveBox.isSelected());
            taskManager.addTask(updatedTask)
                    .subscribeOn(Schedulers.boundedElastic())
                    .publishOn(Schedulers.fromExecutor(SwingUtilities::invokeLater))
                    .subscribe(
    unused -> {},
    err -> statusLabel.setText(" Error updating task: " + err.getMessage()),
    () -> {
        statusLabel.setText(" Task updated: " + id);
        loadTasks();
    }
);

        }
    }

    /**
     * Deletes the currently selected task.
     */
    private void deleteSelectedTask() {
        int row = taskTable.getSelectedRow();
        if (row < 0) {
            statusLabel.setText(" Select a task to delete.");
            return;
        }

        String id = String.valueOf(tableModel.getValueAt(row, 0));
        int confirm = JOptionPane.showConfirmDialog(this, "Delete task " + id + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            taskManager.removeTask(id)
                    .subscribeOn(Schedulers.boundedElastic())
                    .publishOn(Schedulers.fromExecutor(SwingUtilities::invokeLater))
                    .subscribe(
    unused -> {},
    err -> statusLabel.setText(" Error deleting task: " + err.getMessage()),
    () -> {
        statusLabel.setText(" Task deleted: " + id);
        loadTasks();
    }
);
        }
    }

    /**
     * Checks weather safety for the selected task and updates the status column.
     */
    private void checkSelectedWeather() {
        int row = taskTable.getSelectedRow();
        if (row < 0) {
            statusLabel.setText(" Select a task to check weather safety.");
            return;
        }
        String id = String.valueOf(tableModel.getValueAt(row, 0));
        updateWeatherForTask(id);
    }

    /**
     * Fetches weather and updates a task row with safety status.
     *
     * @param taskId the selected task ID
     */
    private void updateWeatherForTask(String taskId) {
        statusLabel.setText(" Fetching weather for Makkah...");

        taskManager.fetchWeather("Makkah")
                .subscribeOn(Schedulers.boundedElastic())
                .publishOn(Schedulers.fromExecutor(SwingUtilities::invokeLater))
                .subscribe(forecast -> {
                    String safetyStatus = forecast.isDangerous()
                            ? "⚠ DANGEROUS"
                            : "✅ SAFE (" + forecast.condition() + ")";
                    updateRowStatus(taskId, safetyStatus);
                    statusLabel.setText(" Update successful for Task ID: " + taskId);
                }, error -> statusLabel.setText(" Weather Error: " + error.getMessage()));
    }

    /**
     * Updates the status column for a matching task row.
     *
     * @param taskId task ID to update
     * @param status new status text
     */
    private void updateRowStatus(String taskId, String status) {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (String.valueOf(tableModel.getValueAt(i, 0)).equals(taskId)) {
                tableModel.setValueAt(status, i, 3);
                break;
            }
        }
    }
}
