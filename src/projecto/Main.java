package projecto;
import javax.swing.*;

import clase.*;
import graficas.*;

public class Main {
    public static void main(String x[])  {
        
        //////// Instancia del objeto de la clase Graficos ////////
        Graficos panel = new Graficos();  
        
        //////// Declaracion e Inicializacion de las Variables ////////
        boolean leido = true, salir = true;
        byte menu = 0;

        do {
            do {
                try {

                    panel.menu(); // Panel grafico Princiapl
                    menu = panel.getVal();
                    leido = true;

                } catch (NumberFormatException nfe) {
                    JOptionPane.showMessageDialog(null, nfe, "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
                    leido = false;
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e, "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
                    leido = false;
                }

                switch(menu) {
                    case 1:
                        JOptionPane.showMessageDialog(null, Presentacion.presentar(), "PRESENTACI\u00d3N", JOptionPane.DEFAULT_OPTION);
                        break; // Break que rompe el case 1
                    case 2:
                        //////// Primer Problema: Lista ////////
                        Palindromo obj = new Palindromo();
                        String word = "";

                        do {
                            salir = true;
                            try {
                                word = JOptionPane.showInputDialog(null, "Palabra: ");
                                if (word.matches(".*[0-9].*") || word.matches(".*[!@#$%&*()_+=|<>?{}\\[\\]~-].*")) {
                                    JOptionPane.showMessageDialog(null, "Se detectaron elementos no validos introducidos como n\u00fameros o s\u00edmbolos", "ADVERTENCIA",  JOptionPane.WARNING_MESSAGE);  
                                    salir = false;
                                }
                            } catch (Exception e) {
                                salir = false;
                                JOptionPane.showMessageDialog(null, e, "ADVERTENCIA",  JOptionPane.WARNING_MESSAGE);
                            } 
                        } while ( !salir );    
                        JOptionPane.showMessageDialog(null, "Su palabra es: " + word + ", esta " + obj.convertir(word) + ", su inversa es: " + obj.invertir(word));
                                             
                        break; // Break que rompe el case 2
                    case 3:
                        //////// Segundo Problema: Cola ////////
                        int option = 0, nd_element = 0, MAX = 0;

                        do {
                            try {
                                MAX = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese MAX: "));
                                salir = true;
                                if (MAX <= 0) {
                                    JOptionPane.showMessageDialog(null, "Datos menor a 0, inv\u00e1lido", "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
                                    salir = false;
                                }
                            } catch (NumberFormatException nfe) {
                                salir = false;
                                JOptionPane.showMessageDialog(null, nfe, "ERROR", JOptionPane.ERROR_MESSAGE);
                            }
                        } while (!salir);

                        Cola cola = new Cola(MAX);

                        do {
                            try {
                                option = Integer.parseInt(JOptionPane.showInputDialog(null, "--Men\u00fa--" +
                                "\n\n1. Insertar elemento" + 
                                "\n\n2. Extraer elemento" + 
                                "\n\n3. Mostrar contenido de la cola" + 
                                "\n\n4. Salir"));
                
                                switch (option) {
                                    case 1:
                                        if (cola.retornarFin() == MAX) {
                                            JOptionPane.showMessageDialog(null, "No hay celdas disponibles su final(" + cola.retornarFin() + ") es igual a su tamaño m\u00e1ximo definido (" + MAX + ")");
                                            break;
                                        }
                                        nd_element = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresar valor a guardar en la cola: "));
                                        cola.insertar(nd_element, MAX);
                                        cola.mostrarC(MAX);
                                        break; // break case 1
                                    case 2:
                                        if ( !cola.ComprobarC() ) {
                                            JOptionPane.showMessageDialog(null, "Valor extra\u00eddo: " + cola.extraer());
                                            cola.mostrarC(MAX);
                                        }  else {
                                            JOptionPane.showMessageDialog(null, "La cola esta vac\u00eda, no tiene elementos con los que trabajar", "INFORMACI\u00d3N", JOptionPane.INFORMATION_MESSAGE);
                                        }
                                        break; // break case 2
                                    case 3:
                                            cola.mostrarC(MAX);
                                        break; // break case 3
                                    case 4:
                                        option = 4;
                                        break; // break case 4
                                    default:
                                        JOptionPane.showMessageDialog(null, "Opci\u00f3n no disponible");
                                        break; // break default
                                }
                            } catch (NumberFormatException nfe) {
                                JOptionPane.showMessageDialog(null, nfe, "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
                            }
                        } while ( option != 4 );
                        break; // Break que rompe el case 3
                    case 4:
                        menu = 4;
                        break; // Break que rompe el case 4
                    default:
                        JOptionPane.showMessageDialog(null, "Opci\u00f3n no encontrada", "ERROR", JOptionPane.ERROR_MESSAGE);
                        break; // Break que rompe el default
                }
            } while ( !leido ); // Salida del segundo do
        } while( menu != 4 );// Salida del do principal 
    }
}