

package restaurante;

/**
 *
 * @author Maxi
 */
public class Postre extends Plato {
private boolean conHelado;
public Postre(String nombre, double precioBase, CategoriaComida categoria, boolean conHelado){
    super(nombre, precioBase, categoria);
    this.conHelado = conHelado;
}
    @Override
    public double calcularPrecio(){
        double resultado = getPrecioBase();
        if(this.conHelado){
            return resultado* 1.15;
        }else{
            return resultado;
        }
    }
    @Override
    public String toString(){
        return getNombre() + " con un precio base de $" + getPrecioBase() + 
           "Categoría: " + getCategoria() +  "con poste: " + conHelado;
    }
    }