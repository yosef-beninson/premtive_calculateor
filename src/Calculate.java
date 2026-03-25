import com.sun.source.tree.IfTree;

import java.util.Objects;

public abstract class Calculate {


//    public static String calculate(String equation) {
//        double part1 = 0;
//        double part2 = 0;
//        if (equation.charAt(0) == '-')
//            return calculateNegativeNumbers(equation);
//        if (equation.contains("/")) {
//            part1 = Double.parseDouble(equation.substring(0, equation.indexOf('/')));
//            part2 = Double.parseDouble(equation.substring(equation.indexOf('/') + 1));
//            return part1 / part2 + "";
//        } else if (equation.contains("x")) {
//            part1 = Double.parseDouble(equation.substring(0, equation.indexOf('x')));
//            part2 = Double.parseDouble(equation.substring(equation.indexOf('x') + 1));
//            return part1 * part2 + "";
//        } else if (equation.contains("-")) {
//            part1 = Double.parseDouble(equation.substring(0, equation.indexOf('-')));
//            part2 = Double.parseDouble(equation.substring(equation.indexOf('-') + 1));
//            return part1 - part2 + "";
//        } else if (equation.contains("+")) {
//            part1 = Double.parseDouble(equation.substring(0, equation.indexOf('+')));
//            part2 = Double.parseDouble(equation.substring(equation.indexOf('+') + 1));
//            return part1 + part2 + "";
//        }
//        return "null";
//    }


//    public static String calculateV2(String equation) {//deprecated
//        String operation = getOperation(equation);
//        if (operation.charAt(1)=='0'&&operation.charAt(0)=='-')
//            calculateNegativeNumbers(equation);
//        if (operation == null)
//            return equation;
//        String part1 = equation.substring(0, equation.indexOf(operation.charAt(0)));
//        String part2 = equation.substring(equation.indexOf(operation.charAt(0)) + 1);
//        if (getOperation(part2) != null)
//            part2 = calculateV2(part2);
//        return calculate(part1 + "" + operation + "" + part2 + "");
//    }

//    public static String calculateNegativeNumbers(String equation) {//deprecated
//        if (equation.charAt(0) != '-')
//            return -1 + "";
//        equation = equation.substring(1);
//        String part1 ="";
//        String part2 ="";
//        part2 = equation.substring(part1.length()+1);
//        if (getOperation(part2)!=null)
//            part2= calculateV2(part2);
//        if (equation.contains("/")) {
//            part1 = (equation.substring(0, equation.indexOf('/')));
//            part2 = (equation.substring(equation.indexOf('/') + 1));
//            return -Double.parseDouble(part1)/ Double.parseDouble(part2) + "";
//        } else if (equation.contains("x")) {
//            part1 = (equation.substring(0, equation.indexOf('x')));
//            part2 = (equation.substring(equation.indexOf('x') + 1));
//            return -Double.parseDouble(part1)* Double.parseDouble(part2) + "";
//        } else if (equation.contains("-")) {
//            part1 = (equation.substring(0, equation.indexOf('-')));
//            part2 = (equation.substring(equation.indexOf('-') + 1));
//            return -Double.parseDouble(part1)- Double.parseDouble(part2) + "";
//        } else if (equation.contains("+")) {
//            part1 = (equation.substring(0, equation.indexOf('+')));
//            part2 = (equation.substring(equation.indexOf('+') + 1));
//            return -Double.parseDouble(part1)+ Double.parseDouble(part2) + "";
//
//        }
//        return -1 + "";
    ////        part1 = equation.substring(0,Integer.parseInt(getOperation(equation).substring(1)));

    /// /        "122-76+7-2"
    /// /          122 - 81
//    }
    public static int[] getIndexOfFirstAndLastBracket(String equation) {
        int[] indexes = new int[2];
        indexes[0] = equation.indexOf("(");
        int index = -1;
        for (int i = 0; i < equation.length(); i++) {
            if (equation.charAt(i) == ')')
                index = i;
        }
        if (index != -1)
            indexes[1] = index;
        return indexes;
    }

    public static boolean hasMultiplicationOrDivision(String[] operations) {
        for (int i = 0; i < operations.length; i++) {
            if (Objects.equals(operations[i], "*") || Objects.equals(operations[i], "/"))
                return true;
        }
        return false;
    }

    public static String[] getFirstOperation(String equation) {
        String symbol = "";
        int index = Integer.MAX_VALUE;
        if (equation.contains("+")) {
            if (equation.indexOf("+") < index) {
                symbol = "+";
                index = equation.indexOf("+");
            }
        }
        if (equation.contains("-")) {
            if (equation.indexOf("-") < index) {
                symbol = "-";
                index = equation.indexOf("-");
            }
        }
        if (equation.contains("*")) {
            if (equation.indexOf("*") < index) {
                symbol = "*";
                index = equation.indexOf("*");
            }
        }
        if (equation.contains("/")) {
            if (equation.indexOf("/") < index) {
                symbol = "/";
                index = equation.indexOf("/");
            }
        }
        String[] operationThenIndex = {symbol, index + ""};
        return operationThenIndex;
    }

    public static String solveEquation(String equation) {
        if (equation.charAt(0) == '-') {
            String temp = "0";
            equation = temp + equation;
        }
        if (equation.contains("(") && equation.contains(")")) {
            int[] bracketsIndexes = getIndexOfFirstAndLastBracket(equation);
            String tempEquation = equation;
            tempEquation = tempEquation.substring(bracketsIndexes[0] + 1, bracketsIndexes[1]);
            tempEquation = solveEquation(tempEquation);
            equation = equation.substring(0, bracketsIndexes[0]) + tempEquation + equation.substring(bracketsIndexes[1]+1);
        }
//        need to check, also does not work with multiple parentheses - need to add sub function to get first and last parentheses
        int countOfOperations = 0;
        String tempString = equation;
        while (true) {
            if (getFirstOperation(tempString)[0].isBlank())
                break;
            tempString = tempString.substring(Integer.parseInt(getFirstOperation(tempString)[1]) + 1);
            countOfOperations++;
        }//1+7-8+3
        double[] numbers = new double[countOfOperations + 1];
        String[] operations = new String[countOfOperations];
        int tempIndex = 0;
        tempString = equation;
        for (int i = 0; i < numbers.length; i++) {
            tempIndex = Integer.parseInt(getFirstOperation(tempString)[1]);
            numbers[i] = Double.parseDouble(tempString.substring(0, (tempIndex == Integer.MAX_VALUE ? tempString.length() : tempIndex)));
            if (tempIndex != Integer.MAX_VALUE) {
                tempString = tempString.substring(tempIndex + 1);
            }
        }
        tempString = equation;
        for (int i = 0; i < operations.length; i++) {
            tempIndex = Integer.parseInt(getFirstOperation(tempString)[1]);
            operations[i] = getFirstOperation(tempString)[0];
            tempString = tempString.substring(tempIndex + 1);
        }//12,51,32,16
        /// -,*,+
        //

        while (numbers.length > 1) {
            if (!hasMultiplicationOrDivision(operations))
                break;
            int indexToSkip = -1;
            double[] tempNumArray = new double[numbers.length - 1];
            for (int i = 0; i < operations.length; i++) {
                if (operations[i] == "*") {
                    tempNumArray[i] = numbers[i] * numbers[i + 1];
                    numbers[i + 1] = Double.MIN_VALUE;
                    operations[i] = null;
                    indexToSkip = i;
                    break;
                }
                if (operations[i] == "/") {
                    tempNumArray[i] = numbers[i] / numbers[i + 1];
                    numbers[i + 1] = Double.MIN_VALUE;
                    operations[i] = null;
                    indexToSkip = i;
                    break;
                }
            }
            tempIndex = 0;
            for (int i = 0; i < numbers.length; i++) {
                if (tempIndex == indexToSkip) {
                    tempIndex++;
                }
                if (i == indexToSkip || i == indexToSkip + 1)
                    continue;
                if (tempNumArray[tempIndex] == 0) {
                    tempNumArray[tempIndex] = numbers[i];
                }
                tempIndex++;

            }
            numbers = tempNumArray;
            tempIndex = 0;
            String[] tempOperationArray = new String[operations.length - 1];
            for (int i = 0; i < operations.length; i++) {
                if (operations[i] != null) {
                    tempOperationArray[tempIndex] = operations[i];
                    tempIndex++;
                }
            }
            operations = tempOperationArray;

        }
        while (numbers.length > 1) {
            double[] tempNumArray2 = new double[numbers.length - 1];
            int indexToSkip = -1;
            for (int i = 0; i < operations.length; i++) {
                if (operations[i] == "+") {
                    tempNumArray2[i] = numbers[i] + numbers[i + 1];
                    numbers[i + 1] = Double.MIN_VALUE;
                    indexToSkip = i + 1;
                    operations[i] = null;
                    break;
                }
                if (operations[i] == "-") {
                    tempNumArray2[i] = numbers[i] - numbers[i + 1];
                    numbers[i + 1] = Integer.MIN_VALUE;
                    indexToSkip = i + 1;
                    operations[i] = null;
                    break;
                }
            }
            tempIndex = 1;
            for (int i = 1; i < numbers.length; i++) {
                if (i == indexToSkip)
                    continue;
                tempNumArray2[tempIndex] = numbers[i];
                tempIndex++;
            }
            tempIndex = 0;
            numbers = tempNumArray2;
            String[] tempOperationArray2 = new String[operations.length - 1];
            for (int i = 0; i < operations.length; i++) {
                if (operations[i] != null) {
                    tempOperationArray2[tempIndex] = operations[i];
                    tempIndex++;
                }
            }
            operations = tempOperationArray2;


        }
        return numbers[0] + "";

    }
}