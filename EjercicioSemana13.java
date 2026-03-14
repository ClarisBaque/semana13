public class EjercicioSemana13 {
    
     // Método que calcula el total de la compra
    public static double calcularTotal(double precio, int cantidad) {
        return precio * cantidad;
    }

    public static void main(String[] args) {
        // Datos de ejemplo
        double precio = 10;
        int cantidad = 3;

        // Llamada al método
        double resultado = calcularTotal(precio, cantidad);

        // Mostrar el resultado
        System.out.println("El total de la compra es: " + resultado);
    }
}