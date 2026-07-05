import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Intro.mostrarIntroConEspera();
        System.out.println("--");
        System.out.println("=======================================");
        System.out.println("XESTOR DE LISTA DA COMPRA (versión 4.0.0)");
        System.out.println("=======================================");
        Xestor xestor = new Xestor();
        Util.imprimirMenuOpcions();
        Scanner scanner = new Scanner(System.in);
        int opcion;
        while ((opcion = Util.obterOpcionUsuario(scanner)) != 4) {
            switch (opcion) {
                case 1:
                    xestionarContidoLista(xestor, scanner);
                    break;
                case 2:
                    xestionarNovoProduto(xestor, scanner);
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

    private static void xestionarContidoLista(Xestor xestor, Scanner scanner) {
        System.out.println("Contido da lista:");
        for (Produto p : xestor.obterProdutos()) {
            System.out.println(p.getNome() + " * " + p.getUnidades() + ", (" + p.getPrecioUnitario() + "€/ud)");
        }
        System.out.println("Precio total: " + xestor.obterPrecioTotal() + "€");
        System.out.println("--");
        System.out.println("Preme ENTER para continuar");
        scanner.nextLine();
        System.out.println("--");
    }

    private static void xestionarNovoProduto(Xestor xestor, Scanner scanner) {
        System.out.print("Nome do produto: ");
        String nome = Util.obterNome(scanner);
        try {
            System.out.print("Precio por unidade: ");
            float precio = Util.obterPrecio(scanner);
            System.out.print("Unidades: ");
            int unidades = Util.obterUnidades(scanner);
            System.out.println("Engadido con éxito");
            xestor.engadirProduto(new Produto(nome, unidades, precio));
        } catch (PrecioInvalidoException | UnidadesInvalidasException e) {
            System.out.println("Debes introducir datos válidos...");
        }
    }
}