package Controlador;

import Conexion.Conexion;
import Modelo.Ventas;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Ctrl_Ventas {
    public boolean guardar(Ventas objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO Ventas VALUES (?,?,?,?,?,?,?)");
            consulta.setInt(1, 0);
            consulta.setInt(2, objeto.getIdSuela());
            consulta.setInt(3, objeto.getIdTrabajador());
            consulta.setInt(4, objeto.getIdCliente());
            consulta.setString(5, objeto.getFecha_venta());
            consulta.setInt(6, objeto.getCantidadvendida());
            consulta.setInt(7, objeto.getTotalventa());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar venta" + e);
        }

        return respuesta;
    }
    
    public boolean actualizar(Ventas objeto, int idVentas) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Ventas SET idSuela = ?,idTrabajador = ?,idCliente = ?, Fecha_Venta = ?, CantidadVendida = ?, Total_Venta = ?  WHERE idVentas = '" + idVentas + "'");
            consulta.setInt(1, objeto.getIdSuela());
            consulta.setInt(2, objeto.getIdTrabajador());
            consulta.setInt(3, objeto.getIdCliente());
            consulta.setString(4, objeto.getFecha_venta());
            consulta.setInt(5, objeto.getCantidadvendida());
            consulta.setInt(6, objeto.getTotalventa());
            
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar venta:" + e);
        }

        return respuesta;
    }
    
    public boolean eliminar(int idVenta) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("DELETE FROM Ventas WHERE idVentas = '" + idVenta + "'");
            consulta.executeUpdate();

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar Venta:" + e);
        }

        return respuesta;
    }
    
}
