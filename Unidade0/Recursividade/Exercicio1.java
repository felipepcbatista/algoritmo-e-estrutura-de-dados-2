package Unidade0.Recursividade;
import java.util.Scanner;

public class Exercicio1 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número de parada: ");
        int n = sc.nextInt();
        System.out.printf("A soma dos números pares até chegar a %d é: %d", n, somaPares(n));
        sc.close();
    }

    public static int somaPares(int n){
        if (n <= 0)
            return 0;
        if (n % 2 == 0)
            return n + somaPares(n-2);
        else
            return somaPares(n-1);
    }
}