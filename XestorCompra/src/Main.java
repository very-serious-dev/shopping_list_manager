import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Intro.mostrarIntroConEspera();
        System.out.println("--");
        System.out.println("=======================================");
        System.out.println("XESTOR DE LISTA DA COMPRA (versión 3.1.0)");
        System.out.println("=======================================");
        Xestor xestor = new Xestor();
        Util.imprimirMenuOpcions();
        Scanner scanner = new Scanner(System.in);
        int opcion;
        while ((opcion = Util.obterOpcionUsuario(scanner)) != 4) {
            switch (opcion) {
                case 1:
                    System.out.println("Contido da lista:");
                    float precioTotal = 0;
                    for (Produto p : xestor.obterProdutos()) {
                        System.out.println(p.getNome() + " * " + p.getUnidades() + ", (" + p.getPrecioUnitario() + "€/ud)");
                        precioTotal += p.getUnidades() * p.getPrecioUnitario();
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
                    xestor.engadirProduto(new Produto(nome, unidades, precio));
                    break;
                case 3:
                    if (!xestor.obterProdutos().isEmpty()) {
                        for (int i = 0; i < xestor.obterProdutos().size(); i++) {
                            Produto produto = xestor.obterProdutos().get(i);
                            System.out.println(i + ". " + produto.getNome() + " x " + produto.getUnidades());
                        }
                        System.out.print("Que produto queres eliminar? ");
                        int indice = Util.obterOpcionUsuario(scanner);
                        if ((indice > 0) && (indice < xestor.obterProdutos().size())) {
                            xestor.eliminarProduto(indice);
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