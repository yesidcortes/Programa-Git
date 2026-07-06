/**
 * Clase principal (App) para la ejecución y prueba del Módulo de Producto 
 * del proyecto Estilo Único.
 * 
 * @author Yesid Cortes
 * @version 1.0
 */
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("--- PRUEBA DE MÓDULO PRODUCTO ---");
        
        // Creamos la instancia del DAO para conectarnos a las funciones
        ProductoDAO productoDAO = new ProductoDAO();
        
        // Ejecutamos el método listar
        List<Producto> lista = productoDAO.listar();
        System.out.println("Productos encontrados en el sistema: " + lista.size());
    }
}