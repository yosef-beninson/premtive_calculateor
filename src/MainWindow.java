import javax.swing.*;
import java.awt.*;

public class MainWindow extends JPanel implements FinalArguments {
    private static JFrame mainWindow;
    public static String equation;
    public static String answer;//for Ans button
    private static JLabel displayProblem;

    public static void setEquation(String equation) {
        MainWindow.equation = equation;
        displayProblem.setText(MainWindow.getEquation());
    }
    public static String getEquation() {
        return MainWindow.equation;
    }

    public static void setAnswer(String answer) {
        MainWindow.answer = answer;
    }

    public MainWindow() {
        this.mainWindow = new JFrame();
        this.mainWindow.setLayout(null);
        this.mainWindow.setSize(470, 520);
        this.mainWindow.setVisible(true);
//        this.mainWindow.setBackground(Color.lightGray);
        this.mainWindow.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.mainWindow.setResizable(false);
        displayProblem = new JLabel();
        displayProblem.setText("");
        displayProblem.setBounds(10, 10, 460, rowOne - 20);
        displayProblem.setFont(numberFont);
        mainWindow.add(displayProblem);
        MainWindow.equation = "";
        MainWindow.setAnswer("0");
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(null);
        buttonPanel.setBounds(0, 80, 470, 520);
        buttonPanel.setBackground(Color.GRAY);

//        NumberButton one = new NumberButton(1,10,40,buttonWidth,buttonHeight);
//        buttonPanel.add(one);
//        JButton one = new JButton();
//        one.setBounds(20,50,60,40);
//        one.setText("1");
//
//        one.setFont(numberFont);
//        buttonPanel.add(one);

        NumberButton one = new NumberButton(1 + "", lineOne, rowTwo, buttonWidth, buttonHeight);
        NumberButton two = new NumberButton(2 + "", lineTwo, rowTwo, buttonWidth, buttonHeight);
        NumberButton three = new NumberButton(3 + "", lineThree, rowTwo, buttonWidth, buttonHeight);
        NumberButton four = new NumberButton(4 + "", lineOne, rowThree, buttonWidth, buttonHeight);
        NumberButton five = new NumberButton(5 + "", lineTwo, rowThree, buttonWidth, buttonHeight);
        NumberButton six = new NumberButton(6 + "", lineThree, rowThree, buttonWidth, buttonHeight);
        NumberButton seven = new NumberButton(7 + "", lineOne, rowFour, buttonWidth, buttonHeight);
        NumberButton eight = new NumberButton(8 + "", lineTwo, rowFour, buttonWidth, buttonHeight);
        NumberButton nine = new NumberButton(9 + "", lineThree, rowFour, buttonWidth, buttonHeight);
        NumberButton zero = new NumberButton(0 + "", lineTwo, rowFive, buttonWidth, buttonHeight);
        NumberButton decimalPoint = new NumberButton(".", lineOne, rowFive, buttonWidth, buttonHeight);
        ActionButton answer = new ActionButton("Ans", lineThree, rowFive, buttonWidth, buttonHeight);
        NumberButton addition = new NumberButton("+", lineFour, rowOne, buttonWidth, buttonHeight);
        NumberButton subtraction = new NumberButton("-", lineFour, rowTwo, buttonWidth, buttonHeight);
        NumberButton multiplication = new NumberButton("*", lineFour, rowThree, buttonWidth, buttonHeight);
        NumberButton division = new NumberButton("/", lineFour, rowFour, buttonWidth, buttonHeight);
        ActionButton equals = new ActionButton("=", lineFour, rowFive, buttonWidth, buttonHeight);
        ActionButton delete = new ActionButton("Del", lineThree, rowOne, buttonWidth, buttonHeight);
        ActionButton clear = new ActionButton("C", lineThree, rowFive, buttonWidth, buttonHeight);
        NumberButton openBracket = new NumberButton("(", lineOne, rowOne, buttonWidth, buttonHeight);
        NumberButton closeBracket = new NumberButton(")", lineTwo, rowOne, buttonWidth, buttonHeight);


        buttonPanel.add(one.numberButton);
        buttonPanel.add(two.numberButton);
        buttonPanel.add(three.numberButton);
        buttonPanel.add(four.numberButton);
        buttonPanel.add(five.numberButton);
        buttonPanel.add(six.numberButton);
        buttonPanel.add(seven.numberButton);
        buttonPanel.add(eight.numberButton);
        buttonPanel.add(nine.numberButton);
        buttonPanel.add(zero.numberButton);
        buttonPanel.add(decimalPoint.numberButton);
//        buttonPanel.add(answer.actionButton);
        buttonPanel.add(addition.numberButton);
        buttonPanel.add(subtraction.numberButton);
        buttonPanel.add(multiplication.numberButton);
        buttonPanel.add(division.numberButton);
        buttonPanel.add(equals.actionButton);
        buttonPanel.add(clear.actionButton);
        buttonPanel.add(delete.actionButton);
        buttonPanel.add(openBracket.numberButton);
        buttonPanel.add(closeBracket.numberButton);
        mainWindow.add(buttonPanel);
        mainWindow.repaint();

    }
}
