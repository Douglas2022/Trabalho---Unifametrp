public class testeEquivalente {

    public static void main(String[] args) {

        int[] numeros = {5, 8, 10};

        int resultado = findVal(numeros, 5);

        if (resultado == 0) {
            System.out.println("Teste passou");
        } else {
            System.out.println("Mutante morto");
        }
    }

    public static int findVal(int[] numeros, int valor) {

        int encontrado = -1;

        // Mutante equivalente
        for (int i = 0; i <= numeros.length - 1; i++) {

            if (numeros[i] == valor) {
                encontrado = i;
            }
        }

        return encontrado;
    }
}