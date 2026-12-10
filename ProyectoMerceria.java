package proyectomerceria;

import java.util.Scanner;

public class ProyectoMerceria {

    public static void main(String[] args) {
        // Mercería mayorista:
        // - Menos de 5 paquetes: NO VENDE
        // - Entre 5 y 15 paquetes: envío 10 USD
        // - Más de 15 paquetes: envío gratis

        int cantidadPaquetes;
        Scanner teclado = new Scanner(System.in);

        // Preguntar por teclado cuántos paquetes son
        System.out.println("Ingrese la cantidad de paquetes:");
        cantidadPaquetes = teclado.nextInt();

        // Evaluar los casos usando else if
        if (cantidadPaquetes <= 0) {
            System.out.println("Cantidad no válida. Debe ingresar un número mayor a 0.");
        } else if (cantidadPaquetes < 5) {
            System.out.println("No se permiten ventas minoristas.");
        } else if (cantidadPaquetes >= 5 && cantidadPaquetes <= 15) {
            System.out.println("El costo del envío es de 10 USD.");
        } else {
            System.out.println("Usted no tiene costo de envío. ¡Muchas gracias por su compra!");
        }

        // Cerrar el Scanner al final del programa
        teclado.close();
    }
}
