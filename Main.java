
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        
        ui();
        

    }

    private static int escolha;
    public static void ui(){
        do { 
            Scanner sc = new Scanner(System.in);
        System.out.println("Bem vindo as compras:");
        System.out.println("Digite o numero do produto que deseja comprar: ");
        System.out.println();
        System.out.println("0. Televisao");
        System.out.println("1. Radio");
        System.out.println("2. Tablet");
        System.out.println("3. Celular");
        System.out.println("4. VideoGame");
        System.out.println("5. Finalizar Compra");

        escolha = sc.nextInt();

        if (escolha < 0 || escolha > 5){
            System.out.println("Por favor selecione uma opçao valida");
            continue;
        } else if (escolha < 5){
            System.out.println("Agora escolha a quantidade: ");

            int quantidade = sc.nextInt();


            Produto.addCarrinho(escolha, quantidade);
        }

        

        } while (escolha != 5);
        
        Produto.finalizarCompra();
    }

}