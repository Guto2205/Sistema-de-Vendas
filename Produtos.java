package ProjetoElétrica.src.com.entities;

public class Produtos {
    private int id;
    private String produto;
    private int quantidade;
    private double preco;
    private double preco_saida;
    private double total_saida;
    private double total_entrada;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getProduto() { return produto; }
    public void setProduto(String produto) { this.produto = produto; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public double getPrecoSaida() { return preco_saida; }
    public void setPrecoSaida(double preco_saida) { this.preco_saida = preco_saida; }

    public double getTotalSaida() { return total_saida; }
    public void setTotalSaida(double total_saida) { this.total_saida = total_saida; }

    public double getTotalEntrada() { return total_entrada; }
    public void setTotalEntrada(double total_entrada) { this.total_entrada = total_entrada; }
}
