package Ciclos;
import java.util.Scanner;
public class Ejercicio3 {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
 
        double sumaMayores = 0, sumaMenores = 0, sumaTotal = 0, nota;
        int contadorMayores = 0, contadorMenores = 0, contadorNotas1 = 0;
        int totalNotas = 0;
        int i;
 
        for (i = 1; i <= 20; i++)
        {
            System.out.print("Ingrese la nota " + i + ": ");
            nota = entrada.nextDouble();
 
            if (nota == 0)
            {
                System.out.println("Se ingresó una nota igual a 0. Programa finalizado.");
                break;
            }
            if (nota < 1 || nota > 10)
            {
                System.out.println("La nota ebe estar entre 1 y 10.");
                i--;
                continue;
            }
 
            sumaTotal += nota;
            totalNotas++;
 
            if (nota >= 6)
            {
                sumaMayores += nota;
                contadorMayores++;
            }
            else
            {
                sumaMenores += nota;
                contadorMenores++;
            }
 
            if (nota == 1)
            {
                contadorNotas1++;
            }
        }
 
        if (totalNotas > 0) {
            System.out.println("\n+====================  Resultados  ====================+");
            if (contadorMayores > 0)
            {
                System.out.println("| Promedio de notas mayores o iguales a 6: " + (sumaMayores / contadorMayores));
            }
            else
            {
                System.out.println("| No hay notas mayores o iguales a 6.");
            }
 
            if (contadorMenores > 0)
            {
                System.out.println("|        Promedio de notas inferiores a 6: " + (sumaMenores / contadorMenores));
            }
            else
            {
                System.out.println("| No hay notas inferiores a 6.");
            }
            System.out.println("|           Cantidad de notas iguales a 1: " + contadorNotas1);
            System.out.println("+------------------------------------------------------|");
            System.out.println("| Promedio total: " + (sumaTotal / totalNotas));
        }
        entrada.close();
    }
}