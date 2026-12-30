package Calc;

public class Calcular {

    public double num1;
    public double num2;
    private String operacion;

    public Calcular(String operacion, double num1, double num2) {
        this.operacion = operacion;
        this.num1 = num1;
        this.num2 = num2;
    }

    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }

    public String getOperacion() {
        return operacion;
    }

    public double calcular() {
        if (operacion == null) {
            throw new IllegalStateException("Operação não definida.");
        }

        return switch (operacion) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            case "/" -> {
                if (num2 == 0) {
                    throw new ArithmeticException("Não é possível dividir por zero.");
                }
                yield num1 / num2;
            }
            default -> throw new IllegalArgumentException("Operação inválida: " + operacion);
        };
    }

    public void resetarOperacion() {
        this.num1 = 0;
        this.num2 = 0;
        this.operacion = null;
    }
}