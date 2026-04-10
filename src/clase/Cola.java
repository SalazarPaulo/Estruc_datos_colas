package clase;
import javax.swing.JOptionPane;

public class Cola {
    private Nodo inicioCola, finalCola;
    String Cola = ""; // para saber cual es el contenido de nuestra cola(apoyar a saber)
    String Arreglo = "";
    int tama, indiceFrente = 0;
    int fin = 0;
// Creando el constructor
public Cola(int MAX) {
    inicioCola = null;
    finalCola= null;  
    tama = 0;  
}
// Comprobamos si hay un primer elemento o no
public boolean ComprobarC() {
    if ( inicioCola == null ) 
        return true;
     else
        return false;
}
// Para saber el inicio de la cola(el valor)
public int inicioCola () {
    return inicioCola.element;
}
// Para saber la longitud de la cola
public int tamanioCola () {
    return tama;
}
// Insertar elementos en la cola
public void insertar(int element, int MAX) {
    Nodo nd = new Nodo(); 
    nd.element = element; //recibimos el elemento y los guardamos en el nodo en el campo element
    nd.siguiente = null; // al ser el ultimo en la lista no tiene hacia donde apuntar por eso el null
    if ( ComprobarC() ) {
        inicioCola = nd; // Si el inicio esta vacio sera igual al nuevo nodo que creamos
        finalCola = nd; // y por ende el elemento al final de la cola es este nuevo elemento que creamos
    } else {
        finalCola.siguiente = nd;
        finalCola = nd;
    }
    tama++;
    fin++;
}  
// Metodo para saber el indice de final
public int retornarFin () {
    if ( tamanioCola() == 0 )
        fin = 0;
    return fin;
}
// Metodo para extraer de la cola
public int extraer () {
    if ( !ComprobarC() ) {
        int element = inicioCola.element;
        if ( inicioCola == finalCola ) {
            inicioCola = null;
            finalCola = null;
        } else {
            inicioCola = (Nodo) inicioCola.siguiente; // para seguir enlanzando los nodos que continuan en nuestra 
        }
        tama--;
        indiceFrente++;
        return element;
    } else {
        return Integer.MAX_VALUE; // para buenas practicas aunque tambien pudimos enviar return 0
    }
}
// Metodo para retornar el indice de frente
public int retornarFrente () {
    if (retornarFin() == 1) {
        indiceFrente = 1;
    } else if ( tamanioCola() == 0 ) 
        indiceFrente = 0;
    return indiceFrente;
} 
// Método para mostrar el contenido de la cola
public void mostrarC (int MAX) {
    // Vamos a imprimir en pantalla el comportamiento de tipo cola, la parte visual
    Nodo  recorrido = inicioCola; // Crear un objeto de tipo nodo, estos objetos de tipo nodo nos apoyan como apuntadores hacia viertos elementos de nuestra cola.
    String Arreglo = "";
    
    String VaciaLL = "";
    int fin = 0;
    
    if( !ComprobarC() )
        Arreglo += "   |   "; // Aqui agregamos el primer | para la cajita de la celda, solo se agregara si se detecta que la cola tendra algun elemento, de lo contrario no lo hara.
        //inicio = recorrido.element;
        //in = inicio; // Esta dando problemas
    while ( recorrido != null ) {
        Cola += recorrido.element + " ";
        Arreglo += recorrido.element + "   |   ";
        fin = recorrido.element;
        
        recorrido = (Nodo) recorrido.siguiente;// ir viendo cuales son los enlaces hacia los siguientes nodos o elementos que estan dentro cola       
    }

    // Mensaje del estado de la cola
    if ( tamanioCola() < (char)MAX ) {
        VaciaLL = "\n                La cola aun tiene elementos";
    } else {
        VaciaLL = "\n                         La cola esta: llena";
    }
     if ( ComprobarC() )
        JOptionPane.showMessageDialog(null, "Total de celdas(MAX): " + MAX + "\n\n" + "   |    |" + "\n\n" + "\n                         La cola esta: vacia" + "\n\nValor de los indices:" + "        Datos de los indices:\n" + "\nFrente(indice): 0" + "                " + "Frente: 0" + "\nFinal(indice): 0" + "                   "  + "Final: 0", "DATOS COLA", JOptionPane.DEFAULT_OPTION) ;
     else
        JOptionPane.showMessageDialog(null, "Total de celdas(MAX): " + MAX + "\n\n" + Arreglo + "\n\n" + VaciaLL + "\n\nValor de los indices:" + "        Datos de los indices:\n" + "\nFrente(indice): " + retornarFrente() + "                " + "Frente: " + inicioCola.element + "\nFinal(indice): " + retornarFin()  + "                   "  + "Final: " + fin, "DATOS COLA", JOptionPane.DEFAULT_OPTION);
     Cola = " "; // Hace que el programa no cuente los espacios si no solo el valor ingresado
}
}