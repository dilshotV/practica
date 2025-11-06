/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicas;

/**
 *
 * @author dilsh
 */
public class ventas {
  
   private String dia ;
   private String producto; 
   private int cantidad;

    @Override
    public String toString() {
        return "ventas{" + "dia=" + dia + ", producto=" + producto + ", cantidad=" + cantidad + '}';
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public ventas(String dia, String producto, int cantidad) {
        this.dia = dia;
        this.producto = producto;
        this.cantidad = cantidad;
    }
}
       


    
    
        

