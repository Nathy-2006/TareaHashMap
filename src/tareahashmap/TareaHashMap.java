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
         // 1. Crear el mapa
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Carlos");
        informacionPersonal.put("edad", 25);
        informacionPersonal.put("ciudad", "Madrid");
        
         // 2. Acceder y modificar valores
        System.out.println("Ciudad actual: " + informacionPersonal.get("ciudad"));
        informacionPersonal.put("ciudad", "Barcelona"); // cambia la ciudad
        informacionPersonal.put("profesion", "Ingeniero"); // agrega la profesión
        
         
         // 3. Verificar existencia de claves
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono", "123-456-789");
            
         }
         // 4. Eliminar una clave
        informacionPersonal.remove("edad");

        // 5. Imprimir el resultado final
        System.out.println("\nContenido final del HashMap:");
        for (String clave : informacionPersonal.keySet()) {
            System.out.println(clave + " -> " + informacionPersonal.get(clave));
        }
    }
    
}
