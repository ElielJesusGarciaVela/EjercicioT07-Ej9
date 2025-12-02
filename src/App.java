public class App {
    public static boolean esPar (int numero){
        return (numero%2==0);
    }
    public static void main(String[] args) throws Exception {
        System.out.println("Introduzca 8 números enteros, pulse INTRO después de cada número: ");
        int[] numeros;
        numeros = new int[8];
        for (int i = 0; i < 8; i++) {
            numeros[i] = Integer.parseInt(System.console().readLine());
        }
        System.out.println();
        System.out.println();
        for (int i = 0; i < 8; i++){
            System.out.print(numeros[i]);
            System.out.println(esPar(numeros[i])?" par":" impar");
        }
    }
}
