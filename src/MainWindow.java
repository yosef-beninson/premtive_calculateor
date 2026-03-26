import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MainWindow extends JPanel implements FinalArguments {
    public static JFrame mainWindow;
    public static String equation;
    public static String answer;//for Ans button
    private static JLabel displayProblem;
    public static KeyListener myListener;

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
//        ActionButton answer = new ActionButton("Ans", lineThree, rowFive, buttonWidth, buttonHeight);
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
        myListener = new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {

            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.isShiftDown()){
                    switch (e.getKeyCode()){
                        case KeyEvent.VK_8:
                            MainWindow.setEquation(MainWindow.getEquation() + "*");
                            return;
                        case KeyEvent.VK_EQUALS:
                            MainWindow.setEquation(MainWindow.getEquation() + "+");
                            return;
                        case KeyEvent.VK_9:
                            MainWindow.setEquation(MainWindow.getEquation() + "(");
                            return;
                        case KeyEvent.VK_0:
                            MainWindow.setEquation(MainWindow.getEquation() + ")");
                            return;
                    }
                }
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_0:
                        MainWindow.setEquation(MainWindow.getEquation() + "0");
                        break;
                    case KeyEvent.VK_1:
                        MainWindow.setEquation(MainWindow.getEquation() + "1");
                        break;
                    case KeyEvent.VK_2:
                        MainWindow.setEquation(MainWindow.getEquation() + "2");
                        break;
                    case KeyEvent.VK_3:
                        MainWindow.setEquation(MainWindow.getEquation() + "3");
                        break;
                    case KeyEvent.VK_4:
                        MainWindow.setEquation(MainWindow.getEquation() + "4");
                        break;
                    case KeyEvent.VK_5:
                        MainWindow.setEquation(MainWindow.getEquation() + "5");
                        break;
                    case KeyEvent.VK_6:
                        MainWindow.setEquation(MainWindow.getEquation() + "6");
                        break;
                    case KeyEvent.VK_7:
                        MainWindow.setEquation(MainWindow.getEquation() + "7");
                        break;
                    case KeyEvent.VK_8:
                        MainWindow.setEquation(MainWindow.getEquation() + "8");
                        break;
                    case KeyEvent.VK_9:
                        MainWindow.setEquation(MainWindow.getEquation() + "9");
                        break;
                    case KeyEvent.VK_DELETE, KeyEvent.VK_BACK_SPACE:
                        if (MainWindow.getEquation().isEmpty())
                            return;
                        MainWindow.setEquation(MainWindow.getEquation().substring(0, MainWindow.getEquation().length() - 1));
                        break;
                    case KeyEvent.VK_SLASH:
                        MainWindow.setEquation(MainWindow.getEquation() + "/");
                        break;
                    case KeyEvent.VK_MINUS:
                        MainWindow.setEquation(MainWindow.getEquation() + "-");
                        break;
                    case KeyEvent.VK_ENTER,KeyEvent.VK_EQUALS:
                        String result = Calculate.solveEquation(MainWindow.getEquation());
                        MainWindow.setEquation(result);
                        MainWindow.setAnswer(result);
                    default:

                }
            }

            @Override
            public void keyReleased(KeyEvent e) {

            }
        };
        mainWindow.addKeyListener(myListener);
    }
}