import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Global.mostrarIntroConEspera();
        System.out.println("--");
        List<Produto> produtos = new ArrayList<>();
        System.out.println("=======================================");
        System.out.println("XESTOR DE LISTA DA COMPRA (versión 3.0)");
        System.out.println("=======================================");
        imprimirMenuOpcions();
        Scanner scanner = new Scanner(System.in);
        int opcion;
        while ((opcion = obterOpcionUsuario(scanner)) != 4) {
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
                        int indice = obterOpcionUsuario(scanner);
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
            imprimirMenuOpcions();
        }

        System.out.println("Grazas por usar a app!");
    }

    private static void imprimirMenuOpcions() {
        System.out.println("1. Ver lista da compra actual");
        System.out.println("2. Engadir produto á lista da compra");
        System.out.println("3. Eliminar produto da lista da compra");
        System.out.println("4. Saír e borrar datos");
        System.out.println("--");
        System.out.print("Escolle unha opción: ");
    }

    /**
     * Le a entrada de usuario e a transforma a int. Se non é un int válido, devolve -1
     *
     * @param scanner Un escaner válido inicializado con System.in
     * @return A entrada de usuario transformada con Integer.parseInt
     */
    private static int obterOpcionUsuario(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}