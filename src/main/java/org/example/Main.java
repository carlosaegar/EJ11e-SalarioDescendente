package org.example;

import java.sql.*;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String contraseña = "ribera";

        String sql = "SELECT NOMBRE, SALARIO " +
                "FROM EMPLEADO " +
                "ORDER BY SALARIO DESC";

        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña);
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String nombre = rs.getString("NOMBRE");
                double salario = rs.getDouble("SALARIO");

                System.out.println("Empleado: " + nombre + " , Salario: " + salario + " €");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
