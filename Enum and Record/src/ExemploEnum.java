// Enum é um conjunto fechado de opções válidas no seu sistema.

enum SinalSemaforo{VERMELHO, VERDE, AMARELO}


public class ExemploEnum {
    public static void main(String[] args) {

    //Veja que a variavel sinalAtual somente pode receber os valores VERDE, VERMELHO ou AMARELO.

    SinalSemaforo sinalAtual = SinalSemaforo.VERDE;
    System.out.println(sinalAtual);

    sinalAtual = SinalSemaforo.VERMELHO;
    System.out.println(sinalAtual);

    }
}
