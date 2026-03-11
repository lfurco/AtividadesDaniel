import java.util.Date;
public class TestaTodoParte {

    static void main(String[] args) {

        // Cria um objeto da classe Cliente independente
        // Cria o objeto-parte
        Cliente cl1 = new Cliente();
        Cliente cl2 = new Cliente(1, "Fulano", "1234", "Rua Chile");

        // Cria o objeto-todo
        Pedido ped1 = new Pedido(10, new Date(), cl2);
        System.out.println(ped1.toString());

    }
}