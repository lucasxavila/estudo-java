package POO.Classe;

// Criando a classe Student
// Com todas as características e compartamentos aplicados

public class Student {
    public enum Color {
        FAIR,
        DARK
    }

    public enum Sex{
        MALE,
        FEMALE
    }

    public static class Lunch{}
    public static class Juice{}

    public String name;
    public int age;
    public Color color;
    public Sex sex;

    void eating(Lunch lunch){
        //NOSSO CÓDIGO AQUI
    }
    void drinking(Juice juice){
        //NOSSO CÓDIGO AQUI
    }
    void running(){
        //NOSSO CÓDIGO AQUI
    }
}
