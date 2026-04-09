import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        int x = 35;
        int y = 24;
        int mult = x * y;

        x += 6;
        x -= 2;

        System.out.println(x);
        System.out.println(y);
        System.out.println(mult);

        //logicos
        // && and
        // || or
        // ! not

        for (int i = 0; i<=10; i++){
            System.out.println(" i+" + i);
        }

        System.out.println("Digite a nota: ");
        double nota = entrada.nextDouble();
        if(nota < 0 || nota > 10){
            System.out.println("invalida");
        }
        else if (nota >= 7){
            System.out.println("Aprovado");
        }
        else if(nota >= 5){
            System.out.println("vai sentar no tridente do capeta");
        }
        else{
            System.out.println("Reprovado");
        }
    }
}
