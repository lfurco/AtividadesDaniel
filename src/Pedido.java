import java.util.Date;

public class Pedido {
    private int id;     // ID do pedido
    private Date data;      // Data do pedido
    private Cliente cliente;        // associação todo-parte
    // Maiuscula - Classe   |   Minuscula - objeto


    // Construtor Vazio
    public Pedido() {
    }

    // Construtor   | Cliente veio pronto, já que está no (Cliente.java), é agregação = independente
    public Pedido(int id, Date data, Cliente cliente) {
        this.id = id;
        this.data = data;
        this.cliente = cliente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public Cliente getCliente() {
        return cliente;
    }

    // Cliente veio pronto, já que está no (Cliente.java), é agregação = independente
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", data=" + data +
                ", cliente=" + cliente +        // Retorna o toString do Cliente (do Cliente.java)
                '}';
    }
}
