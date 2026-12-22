package POO.Enum;

public class SistemaEnumeracao {
    public static void main(String[] args) {
        EstadoBrasileiro eb = EstadoBrasileiro.CEARA;
        System.out.println(eb.name());
        System.out.println(eb.getNome());
        System.out.println(eb.getSingla());
    }
}

/*
    # Ex. com 'valueof()':

    public class SistemaEnumeracao {
        public static void main(String[] args) {
            String nomeString = "SAO_PAULO";
            EstadoBrasileiro eb = EstadoBrasileiro.valueOf(nomeString);
            System.out.println(eb.name());
            System.out.println(eb.getNome());
            System.out.println(eb.getSingla());
        }
    }

    # Para funcionar caso a String nomeString estiver em letras minúsculas:

    EstadoBrasileiro eb = EstadoBrasileiro.valueOf(nomeString.toUpperCase());

    # Para listar todos os estados brasileiros:

    for (EstadoBrasileiro eb: EstadoBrasileiro.values()){}
*/
