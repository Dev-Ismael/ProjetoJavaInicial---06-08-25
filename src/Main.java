import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //  Mostrar os numeros de 1 a 10

        // Mostar os numeros de 1 a 10

//        // WHILE
//        int  numero = 1;
//
//        while(numero <= 10){
//            System.out.println(numero);
//            numero++;
//            // ou numero = numero + 1
//        }
//
//        // DO WHILE
//        int numero2 = 1;
//
//        do {
//            System.out.println(numero2);
//            numero2++;
//            // ou numero = numero + 1
//        }while(numero2 <= 10);
//
//        // FOR
//
//        for (int numero3 = 10; numero3 >= 1; numero3--) {
//            System.out.println(numero3);
//        }


        // EX Fundamental

        // EX1




//        for (int numero4 = 1; numero4 <= 10; numero4++) {
//            System.out.println(numero4);
//        }
//        System.out.println("TEMPO");


        // EX2

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero e 1 a 10: ");
        int n = sc.nextInt();

        for (int numero5 = 1; numero5 <= 10; numero5++) {
            int valor = numero5 * n ;
            System.out.println(n + " X " + numero5 + " = " + (n * numero5));
        }
    }
}