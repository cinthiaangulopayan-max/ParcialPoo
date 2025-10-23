public abstract class ProductoDecorator extends Producto {
    protected Producto producto;

    public ProductoDecorator(Producto producto) {
        super(producto.getNumero());
        this.producto = producto;
    }
}
