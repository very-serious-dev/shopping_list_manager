import java.util.ArrayList;
import java.util.List;

public class Xestor {
    private List<Produto> produtos = new ArrayList<>();

    public List<Produto> obterProdutos() {
        return produtos;
    }

    public void engadirProduto(Produto p) {
        produtos.add(p);
    }

    public void eliminarProduto(int indice) {
        produtos.remove(indice);
    }

    public float obterPrecioTotal() {
        float resultado = 0;
        for (Produto p : produtos) {
            resultado += p.getPrecioUnitario();
        }
        return resultado;
    }
}
