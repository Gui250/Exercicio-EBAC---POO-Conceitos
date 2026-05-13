public class Radio extends Produto{
    public Radio(String nome, double precoFixo, int unidadeProduto) {
        super(nome, precoFixo, unidadeProduto);
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                " | Preço: R$ " + precoFixo +
                " | Unidades: " + unidadeProduto;
    }
}
