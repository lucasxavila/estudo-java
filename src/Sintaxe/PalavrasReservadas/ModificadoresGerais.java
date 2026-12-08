package Sintaxe.PalavrasReservadas;

// As palavras reservadas são as de laranja, por exemplo: static, final e abstract

abstract class Forma { // Classe modelo que não pode ser instanciada com 'new'
    abstract double calcularArea(); // Método obrigatório para quem herdar
}

public class ModificadoresGerais extends Forma {
    public static final double PI = 3.14159; // Constante (final) global da classe (static)
    static int instanciasCriadas = 0;        // Compartilhado entre todos os objetos

    public ModificadoresGerais() {
        instanciasCriadas++;
    }

    @Override
    double calcularArea() {
        return PI * 2 * 2;
    }

    public static void main(String[] args) {
        ModificadoresGerais forma = new ModificadoresGerais();
        System.out.println("Área: " + forma.calcularArea());
        System.out.println("Instâncias: " + ModificadoresGerais.instanciasCriadas);
    }
}
