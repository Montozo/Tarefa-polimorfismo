
import java.util.ArrayList;

public abstract class Produto{

    private String nome;
    private double valor;
    private int quantidadeComprada;
    private int identificador;
    private final static ArrayList<Produto> carrinhoProdutos = new ArrayList();

    public Produto(int quantidade){
        this.quantidadeComprada = quantidade;
    }
    
    public String getNome(){
        return nome;
    }

    public double getValor(){
        return valor;
    }

    public  void setNome(String nome){
        this.nome = nome;
    }

    public void setValor(Double valor){
        this.valor = valor;
    }

    public int getIdentificador(){
        return identificador;
    }

    public void setIdentificador(int identificador){
        this.identificador = identificador;
    }

    


    public static void addCarrinho(int selecao , int quantidade){
        switch (selecao){

            case 0 -> {             
                if(!temProduto(selecao , quantidade)){
                    carrinhoProdutos.add(new Televisao(quantidade));                  
                }
                System.out.println("produto add com sucesso");
                System.out.println(carrinhoProdutos.get(0).quantidadeComprada);
            }

            case 1 -> {
                if(!temProduto(selecao , quantidade)){
                    carrinhoProdutos.add(new Radio(quantidade));
                }
                System.out.println("produto add com sucesso");
                System.out.println(carrinhoProdutos.get(1).quantidadeComprada);
            }
            case 2 -> {
                if(!temProduto(selecao , quantidade)){
                    carrinhoProdutos.add(new Tablet(quantidade));
                }
                System.out.println("produto add com sucesso");
                System.out.println(carrinhoProdutos.get(2).quantidadeComprada);
            }
            case 3 -> {
                if(!temProduto(selecao , quantidade)){
                    carrinhoProdutos.add(new Celular(quantidade));
                }
                System.out.println("produto add com sucesso");
                System.out.println(carrinhoProdutos.get(3).quantidadeComprada);
            }
            case 4 -> {
                if(!temProduto(selecao , quantidade)){
                    carrinhoProdutos.add(new VideoGame(quantidade));
                }
                System.out.println("produto add com sucesso");
                System.out.println(carrinhoProdutos.get(4).quantidadeComprada);
            }
        }
    }


    private static boolean temProduto(int selecao , int quantidade){
        boolean temProduto = false;
        for (int i = 0; i < carrinhoProdutos.size(); i++) {
                    if(carrinhoProdutos.get(i).identificador == selecao){
                        carrinhoProdutos.get(i).quantidadeComprada += quantidade;                        
                        temProduto = true;
                        break;
                    }      
                }
        return temProduto;
    }

    public static void finalizarCompra(){
        System.out.println("Compra finalizada com sucesso!");
        for (int i = 0; i < carrinhoProdutos.size(); i++) {
            System.out.println(carrinhoProdutos.get(i).nome + " quantidade: " + carrinhoProdutos.get(i).quantidadeComprada);
        }
        System.out.println("Total: " + somaFinal());
    }

    private static double somaFinal(){
        double total = 0.0;
        for (int i = 0; i < carrinhoProdutos.size(); i++) {
            total += carrinhoProdutos.get(i).valor * carrinhoProdutos.get(i).quantidadeComprada;
        }
        return total;
    }

}