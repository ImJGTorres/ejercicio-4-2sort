package Vista;

import Modelo.Solution;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.time.StopWatch;

/**
 *
 * @author Gabriel Torres
 */
public class TwoSort {

    public static void main(String[] args) {
        Solution s = new Solution();
        StopWatch tiempo = new StopWatch();
        int n = 7;
        int k = 2;
        int[] nums = {22, 12, 16, 4, 3, 22, 12};

        System.out.println("\n");
        System.out.println("\nINSTANCIA 1:");
        System.out.println("Longitud del arreglo: 7");
        System.out.println("k: 2");
        System.out.println("arreglo de numeros: 22, 12, 16, 4, 3, 22, 12\n");

        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(s.metodoCandido(n, k, nums));
        tiempo.stop();
        long mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos \n");

        System.out.print("RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(s.metodoOptimo(n, k, nums));
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos");

        
        
        n = 20;
        k = 3;
        nums = new int[]{22, 12, 16, 4, 3, 22, 12, 54, 64, 12, 14, 45, 65, 6, 3, 14, 65, 87, 5, 10};
        System.out.println("\n");
        System.out.println("\nINSTANCIA 2:");
        System.out.println("Longitud del arreglo: 20");
        System.out.println("k: 3");
        System.out.println("arreglo de numeros: 22, 12, 16, 4, 3, 2, 12, 54, 64, 12, 14, 45, 65, 86, 3, 14, 65, 87, 5, 10\n");

        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(s.metodoCandido(n, k, nums));
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos \n");

        System.out.print("RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(s.metodoOptimo(n, k, nums));
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos");
        
        
        
        n = 200000;
        k = 100;
        nums = new int[200000];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = (int)(Math.random() * 5000000) + 5000000;
        }
        System.out.println("\n");
        System.out.println("\nINSTANCIA 3:");
        System.out.println("Longitud del arreglo: 200000");
        System.out.println("k: 100");
        System.out.println("arreglo de numeros: ...\n");

        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(s.metodoCandido(n, k, nums));
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos \n");

        System.out.print("RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(s.metodoOptimo(n, k, nums));
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos");
    }
}
