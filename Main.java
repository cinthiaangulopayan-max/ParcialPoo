import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("1105928853", "Geiler Caracas");

        // Creación de productos mediante la fábrica
        Producto camara = ProductoFactory.crearProducto("camara", 1, "Canon", "RP 65");
        Producto impresion = ProductoFactory.crearProducto("impresion", 2, "Color", "3");

        ((Impresion) impresion).addFoto(new Foto("foto1.jpg"));
        ((Impresion) impresion).addFoto(new Foto("foto2.jpg"));

        // Aplicamos el patrón Decorator (agregamos servicios adicionales)
        impresion = new MarcoDecorator(impresion);
        impresion = new FiltroDecorator(impresion);

        // Creamos pedido y añadimos productos
        Pedido pedido = new Pedido(cliente, new Date(), 987654, 5);
        pedido.addProducto(camara);
        pedido.addProducto(impresion);

        // Mostramos el resumen del pedido
        pedido.resumenPedido();
    }
}
