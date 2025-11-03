package Controlador;

import Conexion.Conexion;
import Modelo.Suela;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ctrl_Suela {

    //Metodo para registrar suelas de zapatos
    public boolean guardar(Suela objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO Suela VALUES (?,?,?,?,?,?,?)");
            consulta.setInt(1, 0);
            consulta.setString(2, objeto.getNombresuela());
            consulta.setInt(3, objeto.getCantidad());
            consulta.setString(4, objeto.getColor());
            consulta.setInt(5, objeto.getPrecio());
            consulta.setInt(6, objeto.getTalla());
            consulta.setInt(7, objeto.getIdModelo());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar suela" + e);
        }

        return respuesta;
    }

    // Metodo actualizar
    public boolean actualizar(Suela objeto, int idSuela) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Suela SET Nombresuela = ?, Cantidad = ?, Color = ?, Precio = ?, Talla = ?, idModelo = ? WHERE idSuela = '" + idSuela + "'");
            consulta.setString(1, objeto.getNombresuela());
            consulta.setInt(2, objeto.getCantidad());
            consulta.setString(3, objeto.getColor());
            consulta.setInt(4, objeto.getPrecio());
            consulta.setInt(5, objeto.getTalla());
            consulta.setInt(6, objeto.getIdModelo());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar suela:" + e);
        }

        return respuesta;
    }

    // Metodo para eliminar suela
    public boolean eliminar(int idSuela) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("DELETE FROM Suela WHERE idSuela = '" + idSuela + "'");
            consulta.executeUpdate();

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar suela:" + e);
        }

        return respuesta;
    }

    //actualizar stock de suela
    public boolean actualizarStock(Suela suela, int idSuela) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Suela SET Cantidad = ? WHERE idSuela = '" + idSuela + "'");
            consulta.setInt(1, suela.getCantidad());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar stock de suela:" + e);
        }

        return respuesta;
    }

}
