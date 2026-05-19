
package restaurante;

import java.util.ArrayList;

/**
 *
 * @author Maxi
 */
public class Restaurante {

private String nombre;
private ArrayList<Plato> platosDisponibles;
private ArrayList<Cliente> clientes;
private ArrayList<Pedido> pedidos;

public Restaurante(){
    this.platosDisponibles = new ArrayList<>();
    this.clientes = new ArrayList <>();
    this.pedidos = new ArrayList <>();
    
}

public Restaurante(String nombre){
    this.nombre = nombre;
    this.platosDisponibles = new ArrayList<>();
    this.clientes = new ArrayList <>();
    this.pedidos = new ArrayList <>();
}
public void agregarPlato(Plato plato){
    this.platosDisponibles.add(plato);
    }


public void agregarCliente(Cliente cliente){
    this.clientes.add(cliente);
    }


public void registrarPedido(Pedido pedido){
this.pedidos.add(pedido);
    }

public Cliente buscarClientePorNombre(String nombre){
 for(Cliente unCliente : this.clientes){
    if(unCliente.getNombre().equals(nombre)){
        return unCliente;
    }}
    return null;
    
}
    
public void listarPedidos(){
    for(Pedido unPedido: this.pedidos){
        System.out.println(unPedido.toString());
    }
}

public double recaudacionTotal(){
double totalRecaudado = 0.0;
for(Pedido unPedido : this.pedidos){
    totalRecaudado += unPedido.calcularTotal();
}
return totalRecaudado;
}

@Override 
public String toString(){
        return "Restaurante: " + nombre + " | Pedidos registrados: " + pedidos.size();
    }




    
}
