package Fluxos.EstruturasCondicionais.SwitchCase.Exercicios;

public class PlanoOperadora {
    public static void main(String[] args) {
        String plano = "MIDIA";

        switch (plano) {
            case "BASIC": {
                System.out.println("100 minutos de ligação");
                break;
            }
            case "MIDIA": {
                System.out.println("100 minutos de ligação + WhatsApp e Instagram grátis");
                break;
            }
            case "TURBO": {
                System.out.println("100 minutos de ligação + WhatsApp e Instagram grátis + 5GB YouTube");
                break;
            }
            default:
                System.out.println("Sem plano selecionado");
        }
    }
}
