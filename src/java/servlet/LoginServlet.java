package servlet;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("user_email");
        String password = request.getParameter("user_password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/pruebaUsuarios?useSSL=false&serverTimezone=UTC",
                    "root", "Root123$"
            ); PreparedStatement ps = conexion.prepareStatement(
                    "SELECT * FROM usuario WHERE user_email=? AND user_password=?"
            )) {
                ps.setString(1, email);
                ps.setString(2, password);
                
                ResultSet rs = ps.executeQuery();
                
                if (rs.next()) {
                    // Si encuentra el usuario, redirige a la página de bienvenida
                    response.sendRedirect("bienvenido.jsp");
                } else {
                    // Si no encuentra coincidencia
                    response.sendRedirect("error_login.jsp");
                }
                
                rs.close();
            }

        } catch (IOException | ClassNotFoundException | SQLException e) {
            response.sendRedirect("error_login.jsp");
        }
    }
}
