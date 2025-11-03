package Controlador;

import Conexion.Conexion;
import Modelo.Modelo;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet; 


public class Ctrl_Modelo {
    
    //Metodo para registrar Modelo de zapatos
    public boolean guardar(Modelo objeto){
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try{
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO Modelo VALUES (?,?)");
            consulta.setInt(1, 0);
            consulta.setString(2, objeto.getNombreModelo());
            
            if(consulta.executeUpdate() > 0){
                respuesta = true;
            }
            cn.close();
            
        }catch(SQLException e){
            System.out.println("Error al guardar modelo" + e);
        }
        
        return respuesta;
    }
    //Metodo para consultar si existe la categoria
    public boolean ExisteModelo(String Modelo){
        boolean respuesta = false;
        String sql = "SELECT Nombre_modelo from Modelo where Nombre_modelo = '"+Modelo+"';";
        Statement st;
        
        try{
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()){
                respuesta = true;
            }
            
        }catch(SQLException e){
            System.out.println("Error al consultar modelo" + e);
        }
        
        return respuesta;
    }
    // Metodo actualizar
    public boolean actualizar(Modelo objeto, int idModelo){
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try{
            PreparedStatement consulta = cn.prepareStatement("UPDATE Modelo SET Nombre_modelo = ? WHERE idModelo = '"+idModelo+"'");
            consulta.setString(1, objeto.getNombreModelo());
            
            if(consulta.executeUpdate() > 0){
                respuesta = true;
            }
            cn.close();
            
        }catch(SQLException e){
            System.out.println("Error al actualizar modelo:" + e);
        }
        
        return respuesta;
    }
    // Metodo para eliminar modelo
    public boolean eliminar(int idModelo){
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try{
            PreparedStatement consulta = cn.prepareStatement("DELETE FROM Modelo WHERE idModelo = '"+idModelo+"'");
            consulta.executeUpdate();
            
            if(consulta.executeUpdate() > 0){
                respuesta = true;
            }
            cn.close();
            
        }catch(SQLException e){
            System.out.println("Error al eliminar modelo:" + e);
        }
        
        return respuesta;
    }
}
