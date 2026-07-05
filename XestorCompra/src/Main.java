import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Intro.mostrarIntroConEspera();
        System.out.println("--");
        List<Produto> produtos = new ArrayList<>();
        System.out.println("=======================================");
        System.out.println("XESTOR DE LISTA DA COMPRA (versión 3.1.0)");
        System.out.println("=======================================");
        Util.imprimirMenuOpcions();
        Scanner scanner = new Scanner(System.in);
        int opcion;
        while ((opcion = Util.obterOpcionUsuario(scanner)) != 4) {
            switch (opcion) {
                case 1:
                    System.out.println("Contido da lista:");
                    float precioTotal = 0;
                    for (int i = 0; i < produtos.size(); i++) {
                        Produto produto = produtos.get(i);
                        System.out.println(produto.getNome() + " * " + produto.getUnidades() + ", (" + produto.getPrecioUnitario() + "€/ud)");
                        precioTotal += produto.getUnidades() * produto.getPrecioUnitario();
                    }
                    System.out.println("Precio total: " + precioTotal + "€");
                    System.out.println("Preme ENTER para continuar");
                    scanner.nextLine();
                    break;
                case 2:
                    System.out.print("Nome do produto: ");
                    String nome = scanner.nextLine();
                    System.out.print("\nPrecio por unidade: ");
                    Float precio = Float.parseFloat(scanner.nextLine());
                    System.out.print("\nUnidades: ");
                    Integer unidades = Integer.parseInt(scanner.nextLine());
                    System.out.println("Engadido con éxito");
                    produtos.add(new Produto(nome, unidades, precio));
                    break;
                case 3:
                    if (!produtos.isEmpty()) {
                        for (int i = 0; i < produtos.size(); i++) {
                            Produto produto = produtos.get(i);
                            System.out.println(i + ". " + produto.getNome() + " x " + produto.getUnidades());
                        }
                        System.out.print("Que produto queres eliminar? ");
                        int indice = Util.obterOpcionUsuario(scanner);
                        if ((indice > 0) && (indice < produtos.size())) {
                            produtos.remove(indice);
                        } else {
                            System.out.println("Opción inválida");
                        }
                    } else {
                        System.out.println("Non hai produtos na lista");
                    }
                    break;
                default:
                    System.out.println("Escolle unha opción válida!");
                    break;
            }
            Util.imprimirMenuOpcions();
        }

        System.out.println("Grazas por usar a app!");
    }




}