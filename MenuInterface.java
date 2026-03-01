import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class MenuInterface extends JFrame {
    private JTextArea textArea;
    private static final Color GREEN_HUE;

    // Generate the random green hue once for the program's lifecycle
    static {
        Random rand = new Random();
        int r = rand.nextInt(100);       // Low red
        int g = rand.nextInt(106) + 150; // High green (150-255)
        int b = rand.nextInt(100);       // Low blue
        GREEN_HUE = new Color(r, g, b);
    }

    public MenuInterface() {
        // Basic Frame Setup
        setTitle("Java Menu Interface");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // The Text Box (JTextArea)
        textArea = new JTextArea();
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Create the Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        // Menu Item 1: Date and Time
        JMenuItem dateTimeItem = new JMenuItem("Show Date/Time");
        dateTimeItem.addActionListener(e -> {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
            textArea.setText(dtf.format(LocalDateTime.now()));
        });

        // Menu Item 2: Log to File
        JMenuItem logItem = new JMenuItem("Log to File");
        logItem.addActionListener(e -> {
            try (FileWriter writer = new FileWriter("log.txt")) {
                writer.write(textArea.getText());
                JOptionPane.showMessageDialog(this, "Saved to log.txt");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        // Menu Item 3: Change Background
        JMenuItem colorItem = new JMenuItem("Change Background");
        colorItem.addActionListener(e -> {
            getContentPane().setBackground(GREEN_HUE);
            textArea.setBackground(GREEN_HUE); // Keeps visual consistency
        });

        // Menu Item 4: Exit
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));

        // Adding items to menu
        menu.add(dateTimeItem);
        menu.add(logItem);
        menu.add(colorItem);
        menu.addSeparator();
        menu.add(exitItem);

        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MenuInterface().setVisible(true);
        });
    }
}