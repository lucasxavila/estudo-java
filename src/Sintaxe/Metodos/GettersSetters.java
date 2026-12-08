package Sintaxe.Metodos;

public class GettersSetters {
    private String nome;
    private int idade;

    public String getNome() { // método para leitura
        return nome;
    }

    public void setNome(String nome) { // método para escrita
        this.nome = nome; // 'this' diferencia o atributo do parâmetro
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        } else {
            System.out.println("Idade inválida.");
        }
    }

    public static void main(String[] args) {
        GettersSetters pessoa = new GettersSetters();
        pessoa.setNome("Lucas");
        pessoa.setIdade(24);
        pessoa.setIdade(-5); // testa a validação

        System.out.println(pessoa.getNome() + " - " + pessoa.getIdade());
    }
}
