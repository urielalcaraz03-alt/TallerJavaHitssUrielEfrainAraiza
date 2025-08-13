package Ciclos;
import java.util.Scanner;
public class Ejercicio {
   public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero1, numero2, resultado=0;
        System.out.print("Numero 1: ");
        numero1 = entrada.nextInt();
        System.out.print("Numero 2: ");
        numero2 = entrada.nextInt();
 
        if (numero1<0 && numero2<0) //Ambos negativos
        {
            for (int i = 0; i < -numero2; i++) {
                resultado += -numero1;
            }
        }else  if(numero1<0) 
        {  
            for (int i=0; i<numero2; i++) //Primero negativo
            {
                resultado+=numero1;
            }
        }
        else if(numero2<0){ //segundo negativo
            for (int i=0; i<numero1; i++)
            {
                resultado+=numero2;
            }
        }else  //ambos positivos
        {
            for (int i = 0; i < numero2; i++) {
                resultado += numero1;
            }
        }
 
        System.out.print(numero1 +" multiplicado por "+ numero2 + " es igual a  " + resultado);
        entrada.close();
    }
}