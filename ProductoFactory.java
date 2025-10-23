public class ProductoFactory {

    public static Producto crearProducto(String tipo, int numero, String... params) {
        switch (tipo.toLowerCase()) {
            case "camara":
                return new Camara(numero, params[0], params[1]);
            case "impresion":
                int maxFotos = Integer.parseInt(params[1]);
                return new Impresion(numero, params[0], maxFotos);
            default:
                throw new IllegalArgumentException("Tipo de producto no válido: " + tipo);
        }
    }
}

