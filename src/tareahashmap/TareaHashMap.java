/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareahashmap;

/**
 *
 * @author NATHALIA BARREIRO
 */
import java.util.HashMap;
public class TareaHashMap {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // 1. se crea el mapa
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "maximiliano");
        informacionPersonal.put("edad", 26);
        informacionPersonal.put("ciudad", "Madrid");
        

        System.out.println("Ciudad actual: " + informacionPersonal.get("ciudad"));
        informacionPersonal.put("ciudad", "Barcelona");
        informacionPersonal.put("profesion", "Ingeniero");
        
         
        
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono", "123-456-789");
            
         }
   
        informacionPersonal.remove("edad");

        // Se Imprime el resultado final
        System.out.println("\nContenido final del HashMap:");
        for (String clave : informacionPersonal.keySet()) {
            System.out.println(clave + " -> " + informacionPersonal.get(clave));
        }
    }
    
}
