public class TesteMutacao {

    public static void main(String[] args) {

       
        int[] numeros = {5, 8, 10};

        int resultado = findVal(numeros, 8);

        if (resultado == 1) {
            System.out.println("Teste passou");
        } else {
            System.out.println("Mutante morto");
        }
    }

    public static int findVal(int[] numeros, int valor) {

        int encontrado = -1;

        for (int i = 1; i < numeros.length; i++) {

            if (numeros[i] == valor) {
                encontrado = i;
            }
        }

        return encontrado;
    }
}