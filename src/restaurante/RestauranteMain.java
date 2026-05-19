package restaurante;

/**
 * @author Maxi
 */
public class RestauranteMain {
    public static void main(String[] args) {
        // 1. Creamos el Restaurante
        Restaurante miResto = new Restaurante("El Bodegón de Maxi");

        // 2. Creamos un Cliente
        Cliente cliente1 = new Cliente("Maxi", "maxi@mail.com", "11223344");
        miResto.agregarCliente(cliente1);

        // 3. Creamos algunos Platos
        Plato milanesa = new Comida("Milanesa con Papas", 1200.0, CategoriaComida.PRINCIPAL, true); // +10%
        Plato cerveza = new Bebida("Cerveza Quilmes", 500.0, CategoriaComida.BEBIDA, true); // +20%
        Plato flan = new Postre("Flan con Dulce", 400.0, CategoriaComida.POSTRE, true); // +15%

        miResto.agregarPlato(milanesa);
        miResto.agregarPlato(cerveza);
        miResto.agregarPlato(flan);

        // 4. Creamos un Pedido (Para Delivery)
        Pedido pedido1 = new Pedido(cliente1, MetodoEntrega.DELIVERY);
        
        // Probamos regla: Confirmar sin platos (Debe dar error)
        pedido1.confirmar(); 

        // Agregamos platos
        pedido1.agregarPlato(milanesa); // Precio con guarnición: 1320
        pedido1.agregarPlato(cerveza);  // Precio con alcohol: 600
        
        // Confirmamos ahora que tiene platos
        pedido1.confirmar(); 

        // Probamos regla de descuento con 2 platos (No debería dejar)
        System.out.println("Total con descuento (2 platos): $" + pedido1.aplicarDescuento(10));

        // Agregamos el tercer plato para habilitar descuento
        pedido1.agregarPlato(flan); // Precio con helado/dulce: 460
        // Total acumulado: 1320 + 600 + 460 = 2380
        
        System.out.println("Total con descuento (3 platos, 10% off): $" + pedido1.aplicarDescuento(10));

        // Registramos el pedido en el restaurante
        miResto.registrarPedido(pedido1);

        // Probamos el método entregar
        pedido1.entregar();

        // 5. Revisamos la recaudación del restaurante
        System.out.println("\n--- Reporte del Restaurante ---");
        System.out.println("Recaudación Total: $" + miResto.recaudacionTotal());
    }
}