/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package BBDD;

import java.sql.SQLException;



/**
 *
 * @author Hp
 */
public class prueba {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
       try{ 
        FachadaBBDD f = new FachadaBBDD();
        for(Cliente c: f.getone("Rengoku")){
            System.out.println(c);
            
        }
//        Cliente cc = new Cliente(0, "Kyojuro", "Rengoku", "678945632");
//        f.altaCliente(cc);

       } catch(SQLException ex){
           System.out.println(ex.getMessage());
           
       }
    
    }
}
