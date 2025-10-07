
package javaapplication1;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;


public class HomeForm extends JFrame {
    private CardLayout cardLayout;
    private JPanel cardPanel;

    public HomeForm() {
        // Frame setup
        setTitle("Multi JPanel Example");
        setSize(880, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout setup
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

      
        
        LoginPanel loginpanel = new LoginPanel(cardLayout , cardPanel);
        MainPanel mainpanel = new MainPanel(cardLayout , cardPanel);
        DashBoard dashboard = new DashBoard(cardLayout , cardPanel);
        
        cardPanel.add(loginpanel , "loginPanel");
        //cardPanel.add(mainpanel , "mainPanel");
       // cardPanel.add(dashboard , "dashBoard");
        add(cardPanel);
        // Fullscreen setup
      // Maximize window to fullscreen but keep decorations
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HomeForm::new);
    }
}
