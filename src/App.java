public class App {
    public static void main(String[] args) throws Exception {
        int[] indice = new int[10];

        for (int i = 0; i < indice.length; i++) {
            indice[i] = i;
            System.out.print(indice[i] + " ");
        }

        System.out.println();

        int[] main = new int[10];

        for (int i = 0; i < main.length; i++) {
            main[i] = (int) (Math.random() * 101);
            System.out.print(main[i] + " ");
        }

        System.out.println();
        int contador = 0;
        int numero = 0;

        while (contador == 0) {
            String input = System.console().readLine("Introduzca uno de los números del array: ");
            numero = Integer.parseInt(input);
            for (int i = 0; i < main.length; i++) {
                if (numero == main[i]) {
                    contador++;
                }
            }
            if (contador == 0) {
                System.out.println("Este número no se encuentra en el array");
            }
        }
        System.out.println();

        while (main[0] != numero) {
            
            // Guardamos el último
            int ultimo = main[9]; 
            
            // Desplazamos todos una posición a la derecha
            // Vamos de atrás hacia adelante para no sobrescribir datos
            for (int i = 9; i > 0; i--) {
                main[i] = main[i - 1];
            }
            
            // Ponemos el último al principio
            main[0] = ultimo;
        }

        System.out.println("\nArray rotado:");
        // Imprimimos índices de nuevo para referencia
        for (int i = 0; i < 10; i++) System.out.print(i + "  ");
        System.out.println();
        // Imprimimos el array rotado
        for (int n : main) {
            System.out.print(n + "  ");
        }
    }
}
