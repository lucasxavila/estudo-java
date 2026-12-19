package Fluxos.EstruturasDeRepeticao.For;

// for: Repete um número definido de vezes.

// Estrutura: for(bloco de inicialização; expressão booleana de validação; bloco de atualização) {}

public class ExemploFor {
    public static void main(String[] args) {
        for(int carneirinhos = 1; carneirinhos <= 20; carneirinhos++) {
            System.out.println(carneirinhos + " - Carneirinho(s)");
        }
    }
}

// ou

/*
    public class ExemploFor {
        public static void main(String[] args) {
            int carneirinhos = 1;
            for(; carneirinhos <= 20; ) {
                System.out.println(carneirinhos + " - Carneirinho(s)");
                carneirinhos++;
            }
        }
    }
*/
