public class Celular extends Produto{
    public Celular(String nome, double precoFixo, int unidadesProduto) {
        super(nome, precoFixo, unidadesProduto);
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                " | Preço: R$ " + precoFixo +
                " | Unidades: " + unidadeProduto;
    }
}
