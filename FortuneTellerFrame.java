import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

/**
 * FortuneTellerFrame.java
 * A Java Swing GUI application that displays random fortunes.
 * Inherits from JFrame.
 * IT 2045C - Computer Programming II
 */
public class FortuneTellerFrame extends JFrame {

    // GUI Components
    private JPanel topPanel;
    private JPanel middlePanel;
    private JPanel bottomPanel;
    private JLabel titleLabel;
    private JTextArea fortuneTextArea;
    private JScrollPane scrollPane;
    private JButton fortuneButton;
    private JButton quitButton;

    // Fonts
    private Font titleFont = new Font("Serif", Font.BOLD, 48);
    private Font fortuneFont = new Font("SansSerif", Font.PLAIN, 18);
    private Font buttonFont = new Font("Dialog", Font.BOLD, 20);


    // Fortune data
    private ArrayList<String> fortunes;
    private int lastFortuneIndex = -1;
    private Random random = new Random();
    private int fortuneCount = 0;

    public FortuneTellerFrame() {
        // Set up the JFrame
        setTitle("Fortune Teller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Use Toolkit to set frame to 3/4 of screen width, centered
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int width = (int) (screenSize.width * 0.75);
        int height = (int) (screenSize.height * 0.75);
        setSize(width, height);
        setLocationRelativeTo(null); // center on screen

        // Set layout
        setLayout(new BorderLayout());

        // Initialize fortunes
        setupFortunes();

        // Build panels
        createTopPanel();
        createMiddlePanel();
        createBottomPanel();

        // Add panels to frame
        add(topPanel, BorderLayout.NORTH);
        add(middlePanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    /**
     * Creates the top panel with a title label and an ImageIcon.
     * Text is displayed below the icon.
     */
    private void createTopPanel() {
        topPanel = new JPanel();
        topPanel.setBackground(new Color(72, 61, 139)); // dark purple

        // Load the fortune teller image
        ImageIcon icon = new ImageIcon("FortuneTeller.png");

        // Scale image if it exists
        if (icon.getIconWidth() > 0) {
            Image scaled = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            icon = new ImageIcon(scaled);
        }

        // Create label with text and icon; text below icon
        titleLabel = new JLabel("Fortune Teller", icon, JLabel.CENTER);
        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);
        titleLabel.setHorizontalTextPosition(JLabel.CENTER);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(Color.WHITE);

        topPanel.add(titleLabel);
    }

    /**
     * Creates the middle panel with a JTextArea inside a JScrollPane.
     */
    private void createMiddlePanel() {
        middlePanel = new JPanel(new BorderLayout());

        fortuneTextArea = new JTextArea();
        fortuneTextArea.setFont(fortuneFont);
        fortuneTextArea.setEditable(false);
        fortuneTextArea.setLineWrap(true);
        fortuneTextArea.setWrapStyleWord(true);
        fortuneTextArea.setMargin(new Insets(10, 10, 10, 10));

        scrollPane = new JScrollPane(fortuneTextArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        middlePanel.add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Creates the bottom panel with "Read My Fortune!" and "Quit" buttons.
     * Uses lambda expressions for action listeners.
     */
    private void createBottomPanel() {
        bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(72, 61, 139));

        // Fortune button with lambda
        fortuneButton = new JButton("Read My Fortune!");
        fortuneButton.setFont(buttonFont);
        fortuneButton.addActionListener(e -> {
            int newIndex;
            // Make sure we don't repeat the last fortune
            do {
                newIndex = random.nextInt(fortunes.size());
            } while (newIndex == lastFortuneIndex);

            lastFortuneIndex = newIndex;
            fortuneCount++;

            fortuneTextArea.append("Fortune #" + fortuneCount + ": " + fortunes.get(newIndex) + "\n");

            // Auto-scroll to bottom
            fortuneTextArea.setCaretPosition(fortuneTextArea.getDocument().getLength());
        });

        // Quit button with lambda
        quitButton = new JButton("Quit");
        quitButton.setFont(buttonFont);
        quitButton.addActionListener(e -> System.exit(0));

        bottomPanel.add(fortuneButton);
        bottomPanel.add(quitButton);
    }

    /**
     * Populates the ArrayList with at least 12 humorous fortunes.
     */
    private void setupFortunes() {
        fortunes = new ArrayList<>();
        fortunes.add("You will find a penny. It will not be lucky.");
        fortunes.add("A closed mouth gathers no foot... but yours is wide open.");
        fortunes.add("You will be hungry again in one hour.");
        fortunes.add("The fortune you seek is in another cookie.");
        fortunes.add("Help! I'm trapped in a fortune cookie factory!");
        fortunes.add("You will step on a Lego in the dark tonight.");
        fortunes.add("Your WiFi will disconnect at the worst possible moment.");
        fortunes.add("An unexpected error will occur in your life. Try restarting.");
        fortunes.add("You will laugh at something that isn't funny to be polite.");
        fortunes.add("A surprise awaits you. It's laundry. The surprise is laundry.");
        fortunes.add("You will make a great decision today. This is not that decision.");
        fortunes.add("The stars say you should have gone to bed an hour ago.");
    }

}