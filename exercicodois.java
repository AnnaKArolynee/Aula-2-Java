public class exercicodois {
    public static int encontrarMaior(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("O array não pode ser nulo ou vazio");
        }

        int maior = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maior) {
                maior = array[i];
            }
        }

        return maior;
    }

    public static void main(String[] args) {
        int[] numeros = {10, 25, 3, 99, 42};

        int maior = encontrarMaior(numeros);
        System.out.println("Maior valor: " + maior);
    }
}
