public class Produto {
    private String nome;
    private int unidades;
    private float precioUnitario;

    public Produto(String nome, int unidades, float precioUnitario) {
        this.nome = nome;
        this.unidades = unidades;
        this.precioUnitario = precioUnitario;
    }

    public String getNome() {
        return nome;
    }

    public int getUnidades() {
        return unidades;
    }

    public float getPrecioUnitario() {
        return precioUnitario;
    }
}
