/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package deberarquitecturaalusimulador;
import java.util.Scanner;
/**
 *
 * @author Bryan Zambrano
 */
public class DeberArquitecturaALUSimulador {
//
     public static void main(String[] args) {
         //Deber 6 -Simulador ALU
         //Nombre:Bryan Zambrano 
        Scanner scanner = new Scanner(System.in);
        int choose;

        do {
            System.out.println("Seleccione una opción:");
            System.out.println("1. Unidad Aritmética");
            System.out.println("2. Unidad Lógica");
            System.out.println("3. Desplazamiento");
            System.out.println("4. Salir");
            choose = scanner.nextInt();

            switch (choose) {
                case 1:
                    arithmeticUnit();
                    break;
                case 2:
                    logicUnit();
                    break;
                case 3:
                    shiftUnit();
                    break;
                case 4:
                    System.out.println("Saliendo del programa");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, seleccione una opción válida.");
                    break;
            }
        } while (choose != 4);
    }

    public static void arithmeticUnit() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el primer número binario(4 bits): ");
        String binary1 = scanner.nextLine();
        System.out.println("Ingrese el segundo número binario(4 bits): ");
        String binary2 = scanner.nextLine();

        int decimal1 = Integer.parseInt(binary1, 2);
        int decimal2 = Integer.parseInt(binary2, 2);

        int sum = decimal1 + decimal2;
        int difference = decimal1 - decimal2;
        int product = decimal1 * decimal2;

        System.out.println("Suma : " + Integer.toBinaryString(sum));
        System.out.println("Diferencia : " + Integer.toBinaryString(difference));
        System.out.println("Producto : " + Integer.toBinaryString(product));
    }

    public static void logicUnit() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el primer número binario: ");
        String binary1 = scanner.nextLine();
        System.out.println("Ingrese el segundo número binario: ");
        String binary2 = scanner.nextLine();

        int decimal1 = Integer.parseInt(binary1, 2);
        int decimal2 = Integer.parseInt(binary2, 2);

        int and = decimal1 & decimal2;
        int or = decimal1 | decimal2;
        int xor = decimal1 ^ decimal2;

        System.out.println("AND : " + Integer.toBinaryString(and));
        System.out.println("OR : " + Integer.toBinaryString(or));
        System.out.println("XOR : " + Integer.toBinaryString(xor));
    }

    public static void shiftUnit() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el número binario: ");
        String binary = scanner.nextLine();
        System.out.println("Ingrese la cantidad de posiciones a desplazar: ");
        int shift = scanner.nextInt();

        int decimal = Integer.parseInt(binary, 2);

        int leftShift = decimal << shift;
        int rightShift = decimal >> shift;

        System.out.println("Desplazamiento a la izquierda : " + Integer.toBinaryString(leftShift));
        System.out.println("Desplazamiento a la derecha : " + Integer.toBinaryString(rightShift));
    }
    
}
