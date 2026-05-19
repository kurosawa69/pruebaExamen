

package restaurante;

/**
 *
 * @author Maxi
 */
public abstract class Plato {
private String nombre;
private double precioBase;
private CategoriaComida categoria;
public Plato(){};
public Plato(String nombre, double precioBase, CategoriaComida categoria) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.categoria = categoria;
    }
    public abstract double calcularPrecio();
    
    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public CategoriaComida getCategoria() {
        return categoria;
    }
    @Override
    public String toString(){
    return "Plato: "+ nombre + "Precio base: " + precioBase;
    }
}

