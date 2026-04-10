package clase;
public class Palindromo {

public String convertir (String word) {

    String result = "";        
    char[] palindromo;
    int i, j;
    palindromo = word.toCharArray ();
    j = 0;
    i = palindromo.length - 1;
    // i = de derecha a izquierda, j = izquierda a derecha

    while ( j < i ) {
        if ( palindromo[i] == palindromo[j] ) {
            i--;
            j++;
        } else {
            result = "no es palindromo";  
            break;
        }
    }
    if (i == j)
        result = "es palindromo";
    return result;
}   


public String invertir (String word) { 
    
    String invertido = "";      
    char[] invertir;
    int k;
    invertir = word.toCharArray ();

    for ( k = invertir.length - 1; k >= 0; k-- ){
        invertido += invertir[k];
    }
    return invertido;
}
}
