import javax.swing.*;
import java.awt.*;

public class ActionButton extends JButton {
    JButton actionButton;

    public ActionButton(String text, int placeX, int placeY, int width, int height) {
        this.actionButton = new JButton();
        this.actionButton.addActionListener(event -> {
            String result = "";
            if (text.equals("=")) {
                result = Calculate.solveEquation(MainWindow.getEquation()) + "";
                MainWindow.setEquation(result);
                MainWindow.setAnswer(result);
            } else if (text.equals("C")) {
                MainWindow.setEquation("");
            } else if (text.equals("Del")) {
                if (MainWindow.getEquation().length()==0)
                    return;
                MainWindow.setEquation(MainWindow.getEquation().substring(0, MainWindow.getEquation().length() - 1));
            } else if (text.equals("Ans")) {
                MainWindow.setEquation(MainWindow.getEquation() + "" + MainWindow.answer);
            }
        });
        this.actionButton.setLayout(null);
        this.actionButton.setBounds(placeX, placeY, width, height);
        this.actionButton.setText(text);
        this.actionButton.setFont(new Font("David", Font.BOLD, 30));
        this.actionButton.setFocusPainted(false);
        this.actionButton.setFocusable(false);
    }
}
