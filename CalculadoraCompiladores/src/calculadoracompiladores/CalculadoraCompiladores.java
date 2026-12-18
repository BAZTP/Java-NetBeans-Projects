/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoracompiladores;
import java.util.*;
/**
 *
 * @author alumnos
 * 
 */
public class CalculadoraCompiladores {
       
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double resultado = 0.0;
        boolean continuar = true;
        char operando = ' '; 
        System.out.println("Calculadora Compiladores  Autor:Bryan Zambrano");
        System.out.print("Ingrese el primer número: \n");
        double numero = scanner.nextDouble();
        scanner.nextLine();

        while (continuar) {
            System.out.print("Ingrese la operación (+, -, *, /) o 'N' para salir :\n");
            String input = scanner.nextLine();
            if (input.isEmpty()) {
              //  System.out.println("El resultado acumulado es: " + resultado);
                continue;
          }
            char operacion = input.charAt(0);
            if (operacion == 'n' || operacion == 'N') {
                continuar = false;
            } else if (operacion == '+' || operacion == '-' || operacion == '*' || operacion == '/') {
                // System.out.print("Ingrese el otro número: ");
                double otroNumero = scanner.nextDouble();
                scanner.nextLine();

                switch (operacion) {
                    case '+':
                        resultado = numero + otroNumero;
                        break;
                    case '-':
                        resultado = numero - otroNumero;
                        break;
                    case '*':
                        resultado = numero * otroNumero;
                        break;
                    case '/':
                        if (otroNumero != 0) {
                            resultado = numero / otroNumero;
                        } else {
                            System.out.println("No se puede dividir entre cero.");
                            continuar = false;
                        }
                        break;
                }
                System.out.println("="+ resultado);
                numero = resultado;
                operando = operacion; 
            } else {
                System.out.println("Operación no válida.");
            }
        }
        System.out.println("Gracias");
    }
}