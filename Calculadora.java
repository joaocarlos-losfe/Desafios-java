/**
1. Calculadora Simples (Tema: Matemática Básica)
Descrição: Crie um programa que leia dois números inteiros do usuário via console e realize as operações de soma, subtração, multiplicação e divisão. Use Scanner
para entrada. Trate divisão por zero com uma mensagem de erro.
Dica: Use if-else para verificar o divisor.
*/

public class Calculadora {

    public static boolean isValidArguments(String[] args) {
        if (args.length != 2) return false;

        return true;
    }

    public static boolean isDigit(String value) {
        for (var ch : value.toCharArray()) {
            if (!Character.isDigit(ch) && ch != '.') {
                return false;
            }
        }

        return true;
    }

    public String replace(String value, char digit) {}

    public static double convertToDouble(String value)
        throws IllegalArgumentException {
        if (!isDigit(value) || value.isEmpty()) {
            throw new IllegalArgumentException(
                "Valor de entrada não é um número"
            );
        }

        return Double.parseDouble(value);
    }

    public static void startOperations(Double firstValue, Double secondValue) {
        var sum = firstValue + secondValue;
        var sub = firstValue - secondValue;
        var mult = firstValue * secondValue;
        var div = firstValue / secondValue;

        System.out.printf("sum - sub - mult - div\n");
        System.out.printf("%.2f - %.2f - %.2f - %.2f\n", sum, sub, mult, div);
    }

    public static void main(String[] args) {
        if (isValidArguments(args)) {
            var firstValue = convertToDouble(args[0]);
            var secondValue = convertToDouble(args[1]);

            startOperations(firstValue, secondValue);
        }
    }
}
