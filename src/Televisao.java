public class Televisao extends Produto{
    public Televisao(String nome, double precoFixo, int unidadeProduto ) {
        super(nome, precoFixo, unidadeProduto);
    }


    @Override
    public String toString() {
        return "Nome: " + nome +
                " | Preço: R$ " + precoFixo +
                " | Unidades: " + unidadeProduto;
    }
}
