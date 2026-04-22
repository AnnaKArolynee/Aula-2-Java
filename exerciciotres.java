public class exerciciotres {
    public static boolean elementoExiste(String[] array, String busca) {
        if (array == null || busca == null) {
            return false;
        }

        for (String elemento : array) {
            if (busca.equals(elemento)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        String[] nomes = {"Ana", "Bruno", "Carlos", "Diana"};

        System.out.println(elementoExiste(nomes, "Carlos")); 
        System.out.println(elementoExiste(nomes, "João"));  
    }
}
