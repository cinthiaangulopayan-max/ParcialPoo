public class MarcoDecorator extends ProductoDecorator {

    public MarcoDecorator(Producto producto) {
        super(producto);
    }

    @Override
    public String informacion() {
        return producto.informacion() + " + Marco decorativo";
    }
}
