package Controlador;
import Conexion.Conexion;
import com.itextpdf.text.BadElementException;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Reportes {
    
    
    public void ReporteSuelaMasVendida(){
        Document documento = new Document();
        
        try{
            String ruta = System.getProperty("user.home");
            PdfWriter.getInstance(documento, new FileOutputStream(ruta+"/Desktop/Reporte_SuelaMasVendida.pdf"));
            Image header = Image.getInstance("src/img/header1.jpg");
            header.scaleToFit(650,1000);
            header.setAlignment(Chunk.ALIGN_CENTER);
            //formato al texto
            
            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.add("Reporte creado \n Sebastian Gomez y Jose Espinosa\n\n");
            parrafo.setFont(FontFactory.getFont("Tahoma",18,Font.BOLD, BaseColor.DARK_GRAY));
            parrafo.add("Reporte Suela Mas Vendida\n\n");
            
            documento.open();
            
            documento.add(header);
            documento.add(parrafo);
            
            PdfPTable tabla = new PdfPTable(4);
            tabla.addCell("idSuela");
            tabla.addCell("Nombresuela");
            tabla.addCell("TotalCantidadVendida");
            tabla.addCell("Nombre_modelo");
            
            try{
                Connection cn = Conexion.conectar();
                PreparedStatement pst = cn.prepareStatement(
                        "SELECT * FROM SuelaMasVendida LIMIT 1");
                ResultSet rs = pst.executeQuery();
                if(rs.next()){
                    do{
                        tabla.addCell(rs.getString(1));
                        tabla.addCell(rs.getString(2));
                        tabla.addCell(rs.getString(3));
                        tabla.addCell(rs.getString(4));
                    }while(rs.next());
                    documento.add(tabla);
                }
            }catch(SQLException e){
                System.out.println("Error en:"+e);
            }
            documento.close(); 
            
            JOptionPane.showMessageDialog(null, "Reporte creado");
            
            
        }catch(DocumentException e){
            System.out.println("Error en: "+e);
        } catch (IOException ex) {
            //Logger.getLogger(Reportes.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public void ReporteClientemasComprador(){
        Document documento = new Document();
        
        try{
            String ruta = System.getProperty("user.home");
            PdfWriter.getInstance(documento, new FileOutputStream(ruta+"/Desktop/Reporte_ClienteMasComprador.pdf"));
            Image header = Image.getInstance("src/img/header1.jpg");
            header.scaleToFit(650,1000);
            header.setAlignment(Chunk.ALIGN_CENTER);
            //formato al texto
            
            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.add("Reporte creado \n Sebastian Gomez y Jose Espinosa\n\n");
            parrafo.setFont(FontFactory.getFont("Tahoma",18,Font.BOLD, BaseColor.DARK_GRAY));
            parrafo.add("Reporte Cliente con mas compras (Dinero) \n\n");
            
            documento.open();
            
            documento.add(header);
            documento.add(parrafo);
            
            PdfPTable tabla = new PdfPTable(3);
            tabla.addCell("idCliente");
            tabla.addCell("Nombre Completo");
            tabla.addCell("TotalComprado");
            
            try{
                Connection cn = Conexion.conectar();
                PreparedStatement pst = cn.prepareStatement(
                        "SELECT * FROM ClienteMasComprador LIMIT 1;");
                ResultSet rs = pst.executeQuery();
                if(rs.next()){
                    do{
                        tabla.addCell(rs.getString(1));
                        tabla.addCell(rs.getString(2));
                        tabla.addCell(rs.getString(3));
                    }while(rs.next());
                    documento.add(tabla);
                }
            }catch(SQLException e){
                System.out.println("Error en:"+e);
            }
            documento.close(); 
            
            JOptionPane.showMessageDialog(null, "Reporte creado");
            
            
        }catch(DocumentException e){
            System.out.println("Error en: "+e);
        } catch (IOException ex) {
            //Logger.getLogger(Reportes.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public void TrabajadorConMasVentas(){
        Document documento = new Document();
        
        try{
            String ruta = System.getProperty("user.home");
            PdfWriter.getInstance(documento, new FileOutputStream(ruta+"/Desktop/Reporte_TrabajadorConMasVentas.pdf"));
            Image header = Image.getInstance("src/img/header1.jpg");
            header.scaleToFit(650,1000);
            header.setAlignment(Chunk.ALIGN_CENTER);
            //formato al texto
            
            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.add("Reporte creado \n Sebastian Gomez y Jose Espinosa\n\n");
            parrafo.setFont(FontFactory.getFont("Tahoma",18,Font.BOLD, BaseColor.DARK_GRAY));
            parrafo.add("Reporte Trabajador con mas Ventas\n\n");
            
            documento.open();
            
            documento.add(header);
            documento.add(parrafo);
            
            PdfPTable tabla = new PdfPTable(4);
            tabla.addCell("idVendedor");
            tabla.addCell("Cedula");
            tabla.addCell("Nombre Vendedor");
            tabla.addCell("Cantidad de Ventas ");
            
            try{
                Connection cn = Conexion.conectar();
                PreparedStatement pst = cn.prepareStatement(
                        "SELECT * FROM TrabajadorMasVentas");
                ResultSet rs = pst.executeQuery();
                if(rs.next()){
                    do{
                        tabla.addCell(rs.getString(1));
                        tabla.addCell(rs.getString(2));
                        tabla.addCell(rs.getString(3));
                        tabla.addCell(rs.getString(4));
                    }while(rs.next());
                    documento.add(tabla);
                }
            }catch(SQLException e){
                System.out.println("Error en:"+e);
            }
            documento.close(); 
            
            JOptionPane.showMessageDialog(null, "Reporte creado");
            
            
        }catch(DocumentException e){
            System.out.println("Error en: "+e);
        } catch (IOException ex) {
            //Logger.getLogger(Reportes.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    public void Clientes3ventas(){
        Document documento = new Document();
        
        try{
            String ruta = System.getProperty("user.home");
            PdfWriter.getInstance(documento, new FileOutputStream(ruta+"/Desktop/Reporte_ClientesRecurrentes.pdf"));
            Image header = Image.getInstance("src/img/header1.jpg");
            header.scaleToFit(650,1000);
            header.setAlignment(Chunk.ALIGN_CENTER);
            //formato al texto
            
            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.add("Reporte creado \n Sebastian Gomez y Jose Espinosa\n\n");
            parrafo.setFont(FontFactory.getFont("Tahoma",18,Font.BOLD, BaseColor.DARK_GRAY));
            parrafo.add("Reporte Clientes recurrentes\n\n");
            
            documento.open();
            
            documento.add(header);
            documento.add(parrafo);
            
            PdfPTable tabla = new PdfPTable(3);
            tabla.addCell("idCliente");
            tabla.addCell("Nombre Cliente");
            tabla.addCell("Cantidad de Compras");
            
            try{
                Connection cn = Conexion.conectar();
                PreparedStatement pst = cn.prepareStatement(
                        "SELECT * FROM ClientesFrecuentes");
                ResultSet rs = pst.executeQuery();
                if(rs.next()){
                    do{
                        tabla.addCell(rs.getString(1));
                        tabla.addCell(rs.getString(2));
                        tabla.addCell(rs.getString(3));
                    }while(rs.next());
                    documento.add(tabla);
                }
            }catch(SQLException e){
                System.out.println("Error en:"+e);
            }
            documento.close(); 
            
            JOptionPane.showMessageDialog(null, "Reporte creado");
            
            
        }catch(DocumentException e){
            System.out.println("Error en: "+e);
        } catch (IOException ex) {
            //Logger.getLogger(Reportes.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    public void MasVentasQuePromedio(){
        Document documento = new Document();
        
        try{
            String ruta = System.getProperty("user.home");
            PdfWriter.getInstance(documento, new FileOutputStream(ruta+"/Desktop/Reporte_masVentasQueElpromedio.pdf"));
            Image header = Image.getInstance("src/img/header1.jpg");
            header.scaleToFit(650,1000);
            header.setAlignment(Chunk.ALIGN_CENTER);
            //formato al texto
            
            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.add("Reporte creado \n Sebastian Gomez y Jose Espinosa\n\n");
            parrafo.setFont(FontFactory.getFont("Tahoma",18,Font.BOLD, BaseColor.DARK_GRAY));
            parrafo.add("Reporte Vendedor con mas ventas que el promedio\n\n");
            
            documento.open();
            
            documento.add(header);
            documento.add(parrafo);
            
            PdfPTable tabla = new PdfPTable(4);
            tabla.addCell("idVendedor");
            tabla.addCell("Nombre Vendedor");
            tabla.addCell("Total de Ventas");
            tabla.addCell("Cumplimiento");
            
            try{
                Connection cn = Conexion.conectar();
                PreparedStatement pst = cn.prepareStatement(
                        "SELECT * FROM TrabajadoresComparacionPromedio");
                ResultSet rs = pst.executeQuery();
                if(rs.next()){
                    do{
                        tabla.addCell(rs.getString(1));
                        tabla.addCell(rs.getString(2));
                        tabla.addCell(rs.getString(3));
                        tabla.addCell(rs.getString(4));
                    }while(rs.next());
                    documento.add(tabla);
                }
            }catch(SQLException e){
                System.out.println("Error en:"+e);
            }
            documento.close(); 
            
            JOptionPane.showMessageDialog(null, "Reporte creado");
            
            
        }catch(DocumentException e){
            System.out.println("Error en: "+e);
        } catch (IOException ex) {
            //Logger.getLogger(Reportes.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
}
