package Controlador;

import Conexion.Conexion;
import Modelo.Vendedor;
import Modelo.Vendedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ctrl_Vendedor {
    public boolean guardar(Vendedor objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO Trabajador VALUES (?,?,?,?,?,?)");
            consulta.setInt(1, 0);
            consulta.setString(2, objeto.getNombreTrabajador());
            consulta.setString(3, objeto.getApellidoTrabajador());
            consulta.setInt(4, objeto.getCedula());
            consulta.setString(5, objeto.getTelefono());
            consulta.setString(6, objeto.getFecha_contratacion());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar vendedor" + e);
        }

        return respuesta;
    }
    
    public boolean ExisteVendedor(String Cedula){
        boolean respuesta = false;
        String sql = "SELECT Cedula from Trabajador where Cedula = '"+Cedula+"';";
        Statement st;
        
        try{
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()){
                respuesta = true;
            }
            
        }catch(SQLException e){
            System.out.println("Error al consultar vendedor" + e);
        }
        
        return respuesta;
    }
    
    public boolean actualizar(Vendedor objeto, int idCliente) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Trabajador SET NombreTrabajador = ?, ApellidoTrabajador = ?, Cedula = ?, Telefono = ?, fecha_contratacion = ? WHERE idTrabajador = '" + idCliente + "'");
            consulta.setString(1, objeto.getNombreTrabajador());
            consulta.setString(2, objeto.getApellidoTrabajador());
            consulta.setInt(3, objeto.getCedula());
            consulta.setString(4, objeto.getTelefono());
            consulta.setString(5, objeto.getFecha_contratacion());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar vendedor:" + e);
        }

        return respuesta;
    }

    // Metodo para eliminar suela
    public boolean eliminar(int idVendedor) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("DELETE FROM Trabajador WHERE idTrabajador = '" + idVendedor + "'");
            consulta.executeUpdate();

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar Vendedor:" + e);
        }

        return respuesta;
    }
}
