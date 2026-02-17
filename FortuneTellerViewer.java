import javax.swing.*;

/**
 * FortuneTellerViewer.java
 * Simple main class that creates an instance of FortuneTellerFrame
 * and launches the Fortune Teller application.
 * Uses SwingUtilities.invokeLater to ensure GUI is created on the EDT.
 * IT 2045C - Computer Programming II
 */
public class FortuneTellerViewer {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FortuneTellerFrame frame = new FortuneTellerFrame();
        });
    }
}