package Operadores.Relacionais;

// Operadores relacionais retornam um valor booleano

public class Relacionais {
    public static void main(String[] args) {
        int numero1 = 1;
        int numero2 = 2;

        if (numero1 > numero2) { // true ou false
            System.out.println("Número 1 maior que número 2");
        }

        if (numero1 < numero2) {
            System.out.println("Número 1 menor que número 2");
        }

        if (numero1 >= numero2) {
            System.out.println("Número 1 maior ou igual que número 2");
        }

        if (numero1 <= numero2) {
            System.out.println("Número 1 menor ou igual que número 2");
        }

        if (numero1 == numero2) {
            System.out.println("Número 1 igual que número 2");
        }

        if (numero1 != numero2) {
            System.out.println("Número 1 é diferente de número 2");
        }
    }
}
