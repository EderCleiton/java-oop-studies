//Uma interface é como um contrato.

interface Dispositivo {
    void ligar();

    void desligar();
}
//A classe Televisao está assumindo o compromisso de implementar os métodos definidos na interface Dispositivo.
class Televisao implements Dispositivo {
    @Override
    public void ligar() {
        System.out.println("TV ligada");
    }

    @Override
    public void desligar() {
        System.out.println("TV desligada");
    }
}
//A classe Computador está assumindo o compromisso de implementar os métodos definidos na interface Dispositivo.
class Computador implements Dispositivo {
    @Override
    public void ligar() {
        System.out.println("Computador ligado");
    }

    @Override
    public void desligar() {
        System.out.println("Computador desligado");
    }

}

public class Interface {
    public static void main(String[] args) {
        Dispositivo tv = new Televisao();
        Dispositivo pc = new Computador();

        tv.ligar();
        tv.desligar();
        pc.ligar();
        pc.desligar();
    }
}
