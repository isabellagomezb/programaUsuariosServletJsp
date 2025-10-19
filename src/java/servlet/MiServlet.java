/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author LENOVO
 */
@WebServlet("/registro")
public class MiServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException{
            String nombre = request.getParameter("user_name");
            String email = request.getParameter("user_email");
            String password = request.getParameter("user_password");
            
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                try (Connection conexion = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/pruebaUsuarios?useSSL=false&serverTimezone=UTC",
                        "root", "Root123$"
                ); PreparedStatement ps = conexion.prepareStatement(
                        "INSERT INTO usuario (user_name, user_email, user_password) VALUES (?, ?, ?)"
                )) {
                    
                    ps.setString(1, nombre);
                    ps.setString(2, email);
                    ps.setString(3, password);
                    
                    int filas = ps.executeUpdate();
                    
                    if (filas > 0){
                        response.sendRedirect("exito.jsp");
                    }else {
                        response.sendRedirect("error.jsp");
                    }
                    
                }
                
            }catch (IOException | ClassNotFoundException | SQLException e){
                response.sendRedirect("error.jsp");
            }
            
            
        }
}