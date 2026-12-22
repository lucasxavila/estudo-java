package POO.Comparacao;

public class CarroFabrica {
    public static void main (String [] args){
        Carro carro1 = new Carro("branca","fiat","palio");
        Carro carro2 = new Carro("branca","fiat","palio");
        Carro carro3 = new Carro("branca","fiat","palio");
        Carro carro4 = new Carro("branca","fiat","palio");
        Carro carro5 = new Carro("branca","fiat","palio");
        Carro carro6 = carro1;

        //case01
        System.out.println(carro1 == carro2); //false
        // case01 sempre false, pois são 2 objetos diferentes, ou seja, referências diferentes
        //case02
        System.out.println(carro1 == carro6); //true
        // case02 copia a mesma referência; ambos apontam para o mesmo objeto
        //case03
        System.out.println(carro1.equals(carro2)); //true
        //case04
        System.out.println(carro1.equals(carro3)); //true
    }
}
