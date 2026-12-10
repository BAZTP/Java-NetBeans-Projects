/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arquitectura;

/**
 *
 * @author Bryan Zambrano
 */
public class Arquitectura {
public static int alu(String operation, int operand1, int operand2) {
        int result = 0;

        switch (operation) {
            case "ADD":
                result = operand1 + operand2;
                break;
            case "SUB":
                result = operand1 - operand2;
                break;
            case "AND":
                result = operand1 & operand2;
                break;
            case "OR":
                result = operand1 | operand2;
                break;
            case "XOR":
                result = operand1 ^ operand2;
                break;
            default:
                System.out.println("Operación no válida");
                break;
        }

        return result;
        }
    public static void main(String[] args) {
          int operand1 = 10;
        int operand2 = 6;

        int addResult = alu("ADD", operand1, operand2);
        int subResult = alu("SUB", operand1, operand2);
        int andResult = alu("AND", operand1, operand2);
        int orResult = alu("OR", operand1, operand2);
        int xorResult = alu("XOR", operand1, operand2);

        System.out.println("Operand1 + Operand2 = " + addResult);
        System.out.println("Operand1 - Operand2 = " + subResult);
        System.out.println("Operand1 AND Operand2 = " + andResult);
        System.out.println("Operand1 OR Operand2 = " + orResult);
        System.out.println("Operand1 XOR Operand2 = " + xorResult);
        
      
    }
    
}
