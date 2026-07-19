/**
 * @author Daniela Sánchez Alava
 */
public class Ejercicio8 {
    public static void main(String[] args) {
        double area = calcularArea(5.0, 10.0);
        System.out.println("El área del rectángulo es: " + area);
    }

    public static double calcularArea(double base, double altura) {
        return base * altura;
    }
}