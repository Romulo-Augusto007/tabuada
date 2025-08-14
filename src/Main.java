import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int tabuada = 0;
        int resultado = 0;
        System.out.println("Digite um número e irei mostrar a sua tabuada de 1 a 10: ");
        num = scanner.nextInt();
        while(tabuada < 11){
            resultado = num * tabuada;
            tabuada++;
            System.out.println(resultado);
        }
    }
}