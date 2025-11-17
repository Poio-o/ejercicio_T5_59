public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer
                .parseInt(System.console().readLine("Por favor introduzca la altura del arbol de navidad: "));

        altura = altura - 2;
        for (int j = 0; j < altura - 1; j++) {
            System.out.print(" ");
        }
        System.out.println("*");
        for (int i = 1; i <= altura; i++) {
            for (int j = 0; j < altura - i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i * 2 - 1; j++) {
                if (j == 0 || j == i * 2 - 2 || i == altura) {
                    System.out.print("^");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for (int j = 0; j < altura - 1; j++) {
            System.out.print(" ");
        }
        System.out.println("T");
    }
}
