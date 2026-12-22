package PilaresPOO;

// Encapsulamento: é proteger os dados internos de uma classe e controlar como ele são acessados, atributo 'private'
// Herança: É quando uma classe herda características de outra, 'private' não é herdado -> utiliza-se 'extends'
// Polimorfismo: É a capacidade de um mesmo método ter comportamento diferentes
// Abstração: É expor só o essencial e esconder os detalhes (perguntar o que faz e não como)

public abstract class ServicoMensagemInstantanea {
    public abstract void enviarMensagem();
    public abstract void receberMensagem();

/*
    private boolean validarConectadoInternet() { // método 'private'
        System.out.println("Validando se está conectado a internet");
        return true;
    }

    private void salvarHistoricoMensagem() {
        System.out.println("Salvando o histórico da mensagem");
    }
*/
}
