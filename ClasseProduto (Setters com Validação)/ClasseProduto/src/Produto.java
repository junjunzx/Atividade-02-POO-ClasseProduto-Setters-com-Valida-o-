public class Produto {
    private String nome;
    private double preco;
    
    public Produto(String nome, double preco) {
        this.nome = nome;
        setPreco(preco);
    }
    
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    
    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido! Não pode ser negativo.");
        }
    }
    
    public static void main(String[] args) {
        Produto p1 = new Produto("PC gamer", 3500);
        Produto p2 = new Produto("Mouse", 500); 
        
        System.out.println("Produto: " + p1.getNome() + ", Preço: " + p1.getPreco());
        System.out.println("Produto: " + p2.getNome() + ", Preço: " + p2.getPreco());
    }
}