/**
 * La clase de sistemaGestor es la clase que se encarga de gestionar el sistema.
 * se puede usar para gestionar los usuarios, los productos, las ventas, etc.
 */
public class sistemaGestor {
    // Atributos de la clase 
    /* Estas variables definen el comportamiento inicial del sistema
       antes de procesar cualquier petició
     */

    public static final int MAX_CONECCIONES = 10; 
    /* valor maximo de conexiones permitidas en el sistema. Compartida por todas las instancias de sistemaGestor. No puede ser modificada.
     */

    /**
     * - static significa que este campo pertenece a la CLASE en sí misma,
     *   no a cada objeto individual. No hace falta crear un objeto para usarlo:
     *   puedes acceder con  SistemaGestor.MAX_CONEXIONES  directamente.
     * 
     * - final impide que el valor sea reasignado después de su declaración.
     *   Si intentara escribir  MAX_CONEXIONES = 20;  en cualquier parte
     *   del código, el compilador lanzaría un error inmediatamente.
     *   el límite es siempre 10, sin excepciones.
     * 
     */

     public String imprimirNombre(){
    return "El nombre del Sistema Gestor es: " + MAX_CONECCIONES;
   }



    
}
