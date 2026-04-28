// Miguel José
// 1261944632

public class App {
    public static void main(String[] args) throws Exception {
        int numeros[] = {1,2,3,4,5};

        imprimirArray(numeros);
    }

    public static void imprimirArray(int[] array){

        for(int i : array){
            System.err.println(i);
        }

    }
}
