/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BBDD;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Hp
 */
public class DAOCliente {
    public void altaCliente(Cliente c) throws SQLException{
        Conexion C = new Conexion();
        String sql = "INSERT INTO clientes (nombre, apellido, telefono) VALUES (?, ?, ?)";
         PreparedStatement ps = C.getConn().prepareStatement(sql);
            ps.setString(1, c.getNombre() );
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getTelefono());
            ps.executeUpdate();
    }
    public ArrayList<Cliente> getall() throws SQLException{
        ArrayList<Cliente> listaClientes = new ArrayList();
        Conexion conector = new Conexion();
        Statement stmt = conector.getConn().createStatement();
        String sql = "SELECT * FROM clientes";
        ResultSet rs = stmt.executeQuery(sql);
        while(rs.next()){
            listaClientes.add(new Cliente(rs.getInt("ID"),rs.getString("nombre"),rs.getString("apellido"),rs.getString("telefono")));
        }
        rs.close();
        stmt.close();
        conector.getConn().close();
        return listaClientes;
    }
    public ArrayList<Cliente> getone(String apellido) throws SQLException{
        ArrayList<Cliente> listaClientes = new ArrayList();
        Conexion conector = new Conexion();
        Statement stmt = conector.getConn().createStatement();
        String sql = "SELECT * FROM clientes where apellido='" + apellido + "'";
        ResultSet rs = stmt.executeQuery(sql);
        while(rs.next()){
            listaClientes.add(new Cliente(rs.getInt("ID"),rs.getString("nombre"),rs.getString("apellido"),rs.getString("telefono")));
        }
        rs.close();
        stmt.close();
        conector.getConn().close();
        return listaClientes;
    }
}
