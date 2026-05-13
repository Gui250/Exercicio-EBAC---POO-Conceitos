public class Tablet extends Produto{
    public Tablet(String nome, double precoFixo, int unidadeProduto) {
        super(nome, precoFixo, unidadeProduto);
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                " | Preço: R$ " + precoFixo +
                " | Unidades: " + unidadeProduto;
    }
}
