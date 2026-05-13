public class Produto {
    protected String nome;
    protected final double precoFixo;;
    protected int unidadeProduto = 0;
    public Produto(String nome, double precoFixo, int unidadeProduto) {
        this.nome = nome;
        this.precoFixo = precoFixo;
        this.unidadeProduto = unidadeProduto;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoFixo() {
        return precoFixo;
    }


}
