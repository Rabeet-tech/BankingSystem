import view.LoginFrame;
import javax.swing.*;

public class BankingSystem {
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}
