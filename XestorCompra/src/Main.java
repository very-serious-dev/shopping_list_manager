import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<String> produtos = new ArrayList<>();
        List<Integer> cantidades = new ArrayList<>();
        List<Float> precioUnitario = new ArrayList<>();
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("XESTOR DE LISTA DA COMPRA (versión 1.0)");
        System.out.println("1. Ver lista da compra actual");
        System.out.println("2. Engadir produto á lista da compra");
        System.out.println("3. Eliminar produto da lista da compra");
        System.out.println("4. Saír e borrar datos");
        System.out.println("--");
        System.out.print("Escolle unha opción: ");
        Scanner scanner = new Scanner(System.in);
        int opcion;
        while ((opcion = Integer.parseInt(scanner.nextLine())) != 4) {
            switch (opcion) {
                case 1:
                    System.out.println("Contido da lista:");
                    float precioTotal = 0;
                    for (int i = 0; i < produtos.size(); i++) {
                        System.out.println(produtos.get(i) + " x " + cantidades.get(i) + ", (" + precioUnitario.get(i) + "€/ud)");
                        precioTotal += cantidades.get(i) * precioUnitario.get(i);
                    }
                    System.out.println("Precio total: " + precioTotal + "€");
                    System.out.println("Preme ENTER para continuar");
                    scanner.nextLine();
                    break;
                case 2:
                    System.out.print("Nome do produto: ");
                    String produto = scanner.nextLine();
                    System.out.print("\nPrecio por unidade: ");
                    Float precio = Float.parseFloat(scanner.nextLine());
                    System.out.print("\nUnidades: ");
                    Integer unidades = Integer.parseInt(scanner.nextLine());
                    System.out.println("Engadido con éxito");
                    produtos.add(produto);
                    precioUnitario.add(precio);
                    cantidades.add(unidades);
                    break;
                case 3:
                    for (int i = 0; i < produtos.size(); i++) {
                        System.out.println(i + ". " + produtos.get(i) + " x " + cantidades.get(i) + ", (" + precioUnitario.get(i) + "€/ud)");
                    }
                    System.out.print("Que produto queres eliminar? ");
                    Integer indice = Integer.parseInt(scanner.nextLine());
                    produtos.remove((int) indice);
                    cantidades.remove((int) indice);
                    precioUnitario.remove((int) indice);
                    break;
                default:
                    System.out.println("Escolle unha opción válida!");
                    break;
            }
                    System.out.println("1. Ver lista da compra actual");
                    System.out.println("2. Engadir produto á lista da compra");
                    System.out.println("3. Eliminar produto da lista da compra");
                    System.out.println("4. Saír e borrar datos");
                    System.out.println("--");
                    System.out.print("Escolle unha opción: ");
        }
        System.out.println("Grazas por usar a app!");
    }
}