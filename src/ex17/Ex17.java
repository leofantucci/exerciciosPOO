package ex17;

public class Ex17 {
    public static void main(String[] args) {
        Produto p = new Produto("HD 30GB", 120, 0);
        System.out.println("Nome do produto: " + p.nome);
        p.adicionarAoEstoque(9);
        p.removerEstoque(3);
        System.out.println("Qtd. em estoque: " + p.qtdEstoque);
        System.out.println("Preço: R$" + p.preco);
        System.out.println("VALOR TOTAL: R$" + p.calcularValor());
    }
}