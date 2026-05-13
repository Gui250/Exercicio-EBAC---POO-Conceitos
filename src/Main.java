import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    static ArrayList<Produto> produtos = new ArrayList<>();

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        int i = 1;
        while(i == 1) {
            try {
                System.out.println("*****************");
                System.out.println("Sistema de Compras");
                System.out.println("*****************");
                System.out.println("1 - Para comprar um produto");
                System.out.println("2 - Finalizar compra");

                Scanner sc = new Scanner(System.in);
                int opcao = sc.nextInt();
                if (opcao == 1) {
                   try {
                       System.out.println("Menu de opções");
                       System.out.println("1 - Televisão");
                       System.out.println("2 - Rádio");
                       System.out.println("3 - Videogame");
                       System.out.println("4 - Tablet");
                       System.out.println("5 - Celular");

                       Scanner sc2 = new Scanner(System.in);
                       int opcaoMenu = sc2.nextInt();

                       if (opcaoMenu == 1) {
                           Scanner atributos = new Scanner(System.in);
                           System.out.println("Digite o nome da televisão: ");
                           String nome = atributos.nextLine();
                           System.out.println("Digite o preço da televisão: ");
                           double precoTv = atributos.nextDouble();
                           System.out.println("Quantas unidades deseja comprar? ");
                           int unidadesCompradas = atributos.nextInt();
                           produtos.add(new Televisao(nome, precoTv, unidadesCompradas));
                           menu();
                       }
                       if (opcaoMenu == 2) {
                           Scanner atributos = new Scanner(System.in);
                           System.out.println("Digite o nome do Rádio: ");
                           String nome = atributos.nextLine();
                           System.out.println("Digite o preço do Rádio:  ");
                           double precoRadio = atributos.nextDouble();
                           System.out.println("Quantas unidades deseja comprar? ");
                           int unidadesCompradas = atributos.nextInt();
                           produtos.add(new Radio(nome, precoRadio, unidadesCompradas));
                           menu();
                       }
                       if (opcaoMenu == 3) {
                           Scanner atributos = new Scanner(System.in);
                           System.out.println("Digite o nome do Videogame: ");
                           String nome = atributos.nextLine();
                           System.out.println("Digite o preço do Videogame: ");
                           double precoVideogame = atributos.nextDouble();
                           System.out.println("Quantas unidades deseja comprar? ");
                           int unidadesCompradas = atributos.nextInt();
                           produtos.add(new Videogame(nome, precoVideogame, unidadesCompradas));
                           menu();
                       }
                       if (opcaoMenu == 4) {
                           Scanner atributos = new Scanner(System.in);
                           System.out.println("Digite o nome do Tablet: ");
                           String nome = atributos.nextLine();
                           System.out.println("Digite o preço do Tablet: ");
                           double precoTablet = atributos.nextDouble();
                           System.out.println("Quantas unidades deseja comprar? ");
                           int unidadesCompradas = atributos.nextInt();
                           produtos.add(new Tablet(nome, precoTablet, unidadesCompradas));
                           menu();
                       }
                       if(opcaoMenu == 5) {
                           Scanner atributos = new Scanner(System.in);
                           System.out.println("Digite o nome do Celular: ");
                           String nome = atributos.nextLine();
                           System.out.println("Digite o preço do Celular: ");
                           double precoCelular = atributos.nextDouble();
                           System.out.println("Quantas unidades deseja comprar? ");
                           int unidadesCompradas = atributos.nextInt();
                           produtos.add(new Tablet(nome, precoCelular, unidadesCompradas));
                       }
                   } catch (Exception e) {
                       System.out.println("Error: " + e.getMessage());
                   }
                }
                if(opcao == 2) {
                  for (Produto produto : produtos) {
                      System.out.println(produto.toString());
                  }
                  i = 0;
                }
            } catch (Exception e) {
                System.out.println("Error: " +  e.getMessage());
            }

        }
    }
}
