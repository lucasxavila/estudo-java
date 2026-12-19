package Fluxos.EstruturasCondicionais.SwitchCase;

/*
    # Modo condicional if/else

    public class SistemaMedida {
        public static void main(String[] args) {
            char sigla = 'M';

            if(sigla == 'P')
                System.out.println("PEQUENO");
            else if(sigla == 'M')
                System.out.println("MÉDIO");
            else if(sigla == 'G')
                System.out.println("GRANDE");
            else
                System.out.println("INDEFINIDO");
        }
    }
*/

// switch: Escolhe um caminho entre várias opções.

// Estrutura:
// switch (variavel) {
//  case 1: {
//      LÓGICA AQUI
//  }
//  default:
//      LÓGICA AQUI
// }

public class SistemaMedida {
    public static void main(String[] args) {
        char sigla = 'M';

        switch (sigla) {
            case 'P':{
                System.out.println("PEQUENO");
                break; // para a execução quando for true
            }
            case 'M': {
                System.out.println("MÉDIO");
                break;
            }
            case 'G':{
                System.out.println("GRANDE");
                break;
            }
            default:
                System.out.println("INDEFINIDO");
        }
    }
}
