//Uma forma simples de criar: atributos private final, construtor,
// métodos getNome() e getCafe(), além de equals(), hashCode() e toString().

record PedidoCafe(String Cliente, String cafe){
}

public class ExemploRecord {
    public static void main(String[] args) {
        PedidoCafe pedido = new PedidoCafe("Paulo","Sim");

        // O objeto criado é imutável, não é possivel alterar com .setCliente()

        System.out.println(pedido.Cliente());  //Veja que não se usa .getCliente(), se usa .Cliente()


        System.out.println(pedido);
    }
}
