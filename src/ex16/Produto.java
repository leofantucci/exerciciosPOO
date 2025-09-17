package ex16;

/*16. Métodos em Produto: Na classe Produto, crie um construtor para inicializar
todos os atributos. Implemente um método adicionarAoEstoque(int quantidade) e
removerDoEstoque(int quantidade). Crie também um método para calcular o valor total
do produto em estoque.*/

public class Produto {
    public String nome;
    public double preco;
    public int qtdEstoque = 0;

    Produto(String nome, double preco, int qtd){
        this.nome = nome;
        this.preco = preco;
        this.qtdEstoque = qtd;
    }

    public void adicionarAoEstoque(int quantidade){
        int total = this.qtdEstoque + quantidade;
        this.qtdEstoque = total;
    }

    public void removerEstoque(int quantidade){
        if(this.qtdEstoque >= quantidade){
            this.qtdEstoque = (this.qtdEstoque - quantidade);
        } else{
            System.out.println("ERRO! Você quer remover mais itens do que tem no estoque");
        }
    }

    public double calcularValor(){
        return this.preco * this.qtdEstoque;

    }
}
