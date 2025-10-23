public class FiltroDecorator extends ProductoDecorator {

    public FiltroDecorator(Producto producto) {
        super(producto);
    }

    @Override
    public String informacion() {
        return producto.informacion() + " + Filtro vintage";
    }
}
