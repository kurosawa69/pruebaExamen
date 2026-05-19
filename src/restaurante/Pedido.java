

package restaurante;
import java.util.ArrayList;

/**
 *
 * @author Maxi
 */
public class Pedido implements Descontable, Entregable {
private Cliente cliente;
private ArrayList<Plato> platos;
private MetodoEntrega metodoEntrega;
private boolean confirmado;
private double descuento;

    public Pedido(Cliente cliente, MetodoEntrega metodoEntrega) {
        this.platos = new ArrayList <>();
        this.cliente = cliente;
        this.metodoEntrega = metodoEntrega;
    }
    
    public Pedido(Cliente cliente, MetodoEntrega metodoEntrega, double descuento) {
        this.platos = new ArrayList <>();
        this.cliente = cliente;
        this.metodoEntrega = metodoEntrega;
        this.descuento = descuento;
    }
    public void agregarPlato(Plato plato){
        platos.add(plato);
    }
    public void confirmar(){
        if(this.platos.isEmpty()){
            System.out.println("No se puede realizar un pedido vacio");
        }else if(this.confirmado){
            System.out.println("este pedido ya fue cosado anterioirmente ");
        }else{
    this.confirmado = true; 
            System.out.println("pedido confirmado con exito");
    }}
    
    public double calcularTotal(){
        double sumaPlatos = 0.0;
        for(Plato p : this.platos){
            sumaPlatos += p.calcularPrecio();
        }
        return sumaPlatos;
            
    }
    
    @Override
    public double aplicarDescuento(double porcentaje){
        double precioFinal = calcularTotal();
        if(this.platos.size()>2){
        this.descuento = precioFinal * (porcentaje / 100);
        return precioFinal - this.descuento;}else{
            System.out.println("No hay descuento gil");
            return precioFinal;
        }
        
    }
    @Override
    public void entregar(){
        if(this.metodoEntrega == MetodoEntrega.DELIVERY){
            System.out.println("Pedido en camino hacia"+ cliente.getNombre());
        }else{
        System.out.println("peido listo para servir en mesa");
        }
    }
    
    @Override
    public String toString(){
         return "Pedido de: " + cliente.getNombre() + " | Total sin desc: $" + calcularTotal() + " | Entrega: " + metodoEntrega;
    }
    }
    

