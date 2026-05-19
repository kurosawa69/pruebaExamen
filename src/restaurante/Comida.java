

package restaurante;

/**
 *
 * @author Maxi
 */
public class Comida extends Plato {
private boolean tieneGuarnicion;

    public Comida(String nombre, double precioBase, CategoriaComida categoria, boolean tieneGuarnicion) {
        super(nombre, precioBase, categoria);
        this.tieneGuarnicion = tieneGuarnicion;
    }

    @Override
    public double calcularPrecio(){
        double resultado = getPrecioBase();
        if(this.tieneGuarnicion){
         return resultado * 1.10;
        }else{
        return resultado;}
           
    }
    @Override
    public String toString(){
        return getNombre() + " con un precio base de $" + getPrecioBase() + 
           " [Categoría: " + getCategoria() + " - Tiene Guarnición: " + tieneGuarnicion + "]";
    }
}
