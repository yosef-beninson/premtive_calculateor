import javax.swing.*;
import java.awt.*;

public class NumberButton extends JButton {
    JButton numberButton;

    public NumberButton(String text, int placeX, int placeY, int width, int height) {
        this.numberButton = new JButton();
        this.numberButton.addActionListener(event -> {
//            super.setText(super.getText()+this.getText());
            MainWindow.setEquation(MainWindow.getEquation() + "" + text);

        });
        this.numberButton.setLayout(null);
        this.numberButton.setBounds(placeX, placeY, width, height);
        this.numberButton.setText(text);
        this.numberButton.setFont(new Font("David", Font.BOLD, 30));
        this.numberButton.setFocusPainted(false);
    }

}
