

package restaurante;

/**
 *
 * @author Maxi
 */
public class Bebida extends Plato {
    private boolean esAlcoholica;
    public Bebida(String nombre, double precioBase, CategoriaComida categoria, boolean esAlcoholica){
            super(nombre, precioBase, categoria);
            this.esAlcoholica = esAlcoholica;
    }
    @Override
    public double calcularPrecio(){
        double resultado = getPrecioBase();
        if(this.esAlcoholica){
            return resultado* 1.20;
        }else{
            return resultado;
        }
    }  
     @Override
    public String toString(){
        return getNombre() + " con un precio base de $" + getPrecioBase() + 
           "Categoría: " + getCategoria() +  "con bebida alcoholica:" + esAlcoholica;
    }
}
