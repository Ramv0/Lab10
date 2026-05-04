package taskmanager.api;

import javax.swing.SwingUtilities;

import taskmanager.impl.DefaultSchedulePlanner;
import taskmanager.impl.DefaultTaskManager;
import taskmanager.impl.DefaultTaskService;

/**
 * Application entry point for running the Smart Task Manager Swing UI.
 */
public class MainApp {

    /**
     * Starts the application, creates sample tasks, and opens the GUI.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        TaskService service = new DefaultTaskService();
        SchedulePlanner planner = new DefaultSchedulePlanner();
        TaskManager manager = new DefaultTaskManager(service, planner);

        manager.addTask(new Task(1, "Outdoor Maintenance", true)).subscribe();
        manager.addTask(new Task(2, "System Documentation", false)).subscribe();
        manager.addTask(new Task(3, "Equipment Transport", true)).subscribe();

        SwingUtilities.invokeLater(() -> {
            SmartTaskManagerFrame frame = new SmartTaskManagerFrame(manager);
            frame.setTitle("Smart Task Manager - Group Project");
            frame.setVisible(true);
        });
    }
}
