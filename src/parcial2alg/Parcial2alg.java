/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial2alg;

import java.util.Scanner;

/**
 *
 * @author Paul Granados
 */
public class Parcial2alg {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opc;
        Scanner lector = new Scanner(System.in);
        do {
            System.out.println("+++++++++++ Calculadora de Matrices ++++++++");
            System.out.println("1. (2A)+(3B)");
            System.out.println("2. A-B");
            System.out.println("3. (4A)-(3B)");
            System.out.println("4. SALIR");
            opc = lector.nextInt();
            switch (opc) {
                case 1: {
                    opc1();
                    break;
                }
                case 2: {
                    opc2();
                    break;
                }
                case 3: {
                    opc3();
                    break;
                }

                case 4:
                    break;
                default:
                    System.out.println("Revise operación");
                    break;
            }
        } while (opc != 4);
    }

    public static void opc1() {
        int[][] A = new int[2][3];
        int[][] B = new int[2][3];
        int[][] R = new int[2][3];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese los valores de A");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("ingrese los valores de B");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        System.out.println("RESULTADO");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                R[i][j] = 2 * A[i][j] + 3 * B[i][j];
                System.out.print("|" + R[i][j] + "|");
            }
            System.out.println();
        }
    }

    public static void opc2() {
        int[][] A = new int[2][3];
        int[][] B = new int[2][3];
        int[][] R = new int[2][3];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese los valores de A");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("ingrese los valores de B");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        System.out.println("RESULTADO");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                R[i][j] = A[i][j] - B[i][j];
                System.out.print("|" + R[i][j] + "|");
            }
            System.out.println();
        }
    }

    public static void opc3() {
        int[][] A = new int[2][3];
        int[][] B = new int[2][3];
        int[][] R = new int[2][3];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese los valores de A");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("ingrese los valores de B");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        System.out.println("RESULTADO");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                R[i][j] = 4 * A[i][j] - 3 * B[i][j];
                System.out.print("|" + R[i][j] + "|");
            }
            System.out.println();
        }
    }
}
