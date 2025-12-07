package Modelo;

/**
 *
 * @author Gabriel Torres
 */
public class Solution {
    
    public Solution() {
        
    }
    
    public int metodoCandido(int n, int k, int arr[]) {
    int valido, respuesta = 0;
    for(int i = 0; i<=n-k-1; i++) {
            valido = 0;
            for(int j = i; j<i+k; j++) {
                if (arr[j] < 2*arr[j+1]) {
                    valido++;
                }
            }
            if (valido == k) {
                respuesta++;
            }
        }
        return respuesta;
    }
    
   
    
    
    public int metodoOptimo(int n, int k, int arr[]) {
        int valido = 0;
        int respuesta = 0;
        for(int i = 0; i<n-1; i++) {
            if(arr[i] < 2*arr[i+1]) {
                valido++;
            } else {
                valido = 0;
            }

            if (valido>=k) {
                respuesta++;
            }
        }
        return respuesta;
    }
    

}