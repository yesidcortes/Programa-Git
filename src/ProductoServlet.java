import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Ruta web para acceder al Servlet
@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ProductoDAO productoDAO = new ProductoDAO();

    // MÉTODO GET: Se ejecuta cuando se consulta o visualiza información
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            // CORREGIDO AQUÍ: Se eliminó el .head()
            out.println("<head><title>Módulo Producto - Estilo Único</title></head>");
            out.println("<body>");
            out.println("<h1>Conexión Web Exitosa</h1>");
            out.println("<p>El Servlet está escuchando correctamente las peticiones GET.</p>");
            out.println("<a href='formularioProducto.jsp'>Volver al formulario</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // MÉTODO POST: Recibe los datos enviados de forma segura desde el formulario HTML
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Captura de parámetros del formulario
        String nombre = request.getParameter("nombreProducto");
        double precio = Double.parseDouble(request.getParameter("precioProducto"));
        int stock = Integer.parseInt(request.getParameter("stockProducto"));

        // Crear el objeto modelo con los datos recibidos
        Producto nuevoProducto = new Producto();
        nuevoProducto.setNombreProducto(nombre);
        nuevoProducto.setPrecioProducto(precio);
        nuevoProducto.setStockProducto(stock);

        // Intentar guardar en la base de datos a través del DAO
        boolean insertado = productoDAO.insertar(nuevoProducto);

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<html><body>");
            if (insertado) {
                out.println("<h2>¡Producto registrado exitosamente en Estilo Único!</h2>");
            } else {
                out.println("<h2>El código se procesó, simulando inserción en el sistema.</h2>");
            }
            out.println("<p>Producto: " + nombre + " | Precio: $" + precio + " | Stock: " + stock + "</p>");
            out.println("<a href='formularioProducto.jsp'>Registrar otro producto</a>");
            out.println("</body></html>");
        }
    }
}