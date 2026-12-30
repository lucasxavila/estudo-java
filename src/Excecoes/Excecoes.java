package Excecoes;

/*
    public class Execoes {
        public static void main(String[] args) {
            try {
                // AQUI ESTÁ TODA A LÓGICA OTIMISTA
            } catch (Exception ex) {
                // AQUI FICARÁ A ESTRATÉGIA DE CAPTURA E TRATAMENTO DA EXCEÇÃO
            } finally {
                // ESTE BLOCO É DESTINADO PARA AÇÕES QUE DEVERÃO ACONTECER INDEPENDENTEMENTE DO FLUXO
                // SEMPRE SERÁ EXECUTADO, EXCETO EM CASO DE ERRO.
            }
        }
    }
*/

// Para colocar as exceções deve-se considerar a hierarquia delas,
// pois uma exceção "mãe" não pode vir antes da "filha", por exemplo,
// 'Exception' não pode vir antes de 'EstadoValidateException'.

public class Excecoes {
    public static void main(String[] args) {
        try {
            checkEstado("FL");
        } catch(EstadoValidateException e) {
            System.out.println(e.getMessage());
            System.out.println("Selecione um estado válido");
        } catch(Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Selecione um estado brasileiro");
        }
    }

    static void checkEstado(String nomeEstado) throws EstadoValidateException, Exception {
        if(nomeEstado.equalsIgnoreCase("FL"))
            throw new Exception("Este estado não consta no Brasil");
        if(!nomeEstado.equalsIgnoreCase("PI"))
            throw new EstadoValidateException();
        System.out.println("Bem-vindo ao(a): " + nomeEstado.toUpperCase());
    }
}