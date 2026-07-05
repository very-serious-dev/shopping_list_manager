import java.util.Scanner;

public class Util {

    /**
     * Imprime menú principal
     */
    public static void imprimirMenuOpcions() {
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
    public static int obterOpcionUsuario(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static float obterPrecio(Scanner scanner) throws PrecioInvalidoException {
        try {
            return Float.parseFloat(scanner.nextLine());
        } catch (NumberFormatException e) {
            throw new PrecioInvalidoException();
        }
    }

    public static int obterUnidades(Scanner scanner) throws UnidadesInvalidasException {
        try {
            int result = Integer.parseInt(scanner.nextLine());
            if (result > 0) {
                return result;
            }
            throw new UnidadesInvalidasException();
        } catch (NumberFormatException e) {
            throw new UnidadesInvalidasException();
        }
    }

    public static String obterNome(Scanner scanner) {
        String nome = scanner.nextLine();
        String variable = nome;
        // Aquí tienes el código necesario para pasar tu variable tipo
        // String a mayúsculas, sólo en el caso de que no empiece por
        // una letra mayúscula
        if (!variable.startsWith("a") && !variable.startsWith("b")
            /* Completa aquí con el resto de letras del abecedario*/) {
            variable = variable.toUpperCase();
            return variable;
        }
        throw new RuntimeException("ERROR");
    }
}
