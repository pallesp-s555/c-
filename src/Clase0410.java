
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author Jorge
 */
public class Clase0410 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic 
       // Cliente cliente=new Cliente(1,"Jorge",96);
      //  Cliente cliente2=new Cliente(2,"Daniel",80);
        
//        System.out.println("1."+cliente.getCodigo());
//        System.out.println("2."+cliente.getNombre());
//        System.out.println("3."+cliente.getEdad());
//        System.out.println("++++++++++++++++++");
//        System.out.println("1."+cliente2.getCodigo());
//        System.out.println("2."+cliente2.getNombre());
//        System.out.println("3."+cliente2.getEdad());
//List<Cliente> listaCliente = new Arraylist<>();
//
//listaCliente.add(new Cliente(1,"Maria"33));
//listaCliente.add(new Cliente(2,"Fernanda"23));
//listaCliente.add(new Cliente(3,"Luis david"43));
//
//for (Cliente clienteVer :) 
List<Cliente> listaCliente = new Arraylist<>();
String nombre;
Integer codigo,edad
        Scanner lector=new scanner(System.in);
        System.out.println("Ingrese codigo");
        codigo=lector.nextIn();
        System.out.println("Ingrese nombre");
        nombre=lector.nextIn();
        System.out.println("Ingrese edad");
        edad=lector.nextIn();
        listaCliente.add(new Cliente(codigo,nombre,edad));
        System.out.println("Desea repetir");
        pregunta = lector
    }
    
}
