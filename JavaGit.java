import java.util.Scanner;

public class JavaGit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        menu();
    }

    private static void menu() {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("===================================================");
            System.out.println("Hola, bienvenido al menu. Por favor selecciona tu opcion:");
            System.out.println("===================================================");
            System.out.println("1. Decimal a binario");
            System.out.println("2. Binario a decimal");
            System.out.println("3. Decimal a base 8");
            System.out.println("4. Base 8 a decimal");
            System.out.println("5. Salir");
            System.out.println("===================================================");
            System.out.print("Opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    decimalABinario();
                    break;
                case 2:
                    binarioADecimal();
                    break;
                case 3:
                    decimalABase8();
                    break;
                case 4:
                    base8ADecimal();
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no válida, intenta nuevamente.");
            }
            System.out.println();
        } while (opcion != 5);
    }

   
    private static void decimalABinario() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Dame el numero para transformarlo");
        int numero = scanner.nextInt();
        String numBinario = "";

        if (numero == 0) {
            numBinario = "0";
        } else {
            while (numero > 0) {
                numBinario = (numero % 2) + numBinario;
                numero = numero / 2;
            }
        }

        while (numBinario.length() < 32) {
            numBinario = "0" + numBinario;
        }

        System.out.println("Numero en binario: " + numBinario);
    }

   
    private static void binarioADecimal() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Dame el numero binario para convertirlo a decimal:");
        String binario = scanner.next();
        int decimal = 0;

        for (int i = 0; i < binario.length(); i++) {
            char bit = binario.charAt(binario.length() - 1 - i);
            if (bit == '1') {
                decimal += Math.pow(2, i);
            } else if (bit != '0') {
                System.out.println("Error: el número no es binario.");
                return;
            }
        }

        System.out.println("Numero en decimal: " + decimal);
    }

   
    private static void decimalABase8() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Dame el numero para transformarlo a base 8:");
        int numero = scanner.nextInt();
        String numOctal = "";

        if (numero == 0) {
            numOctal = "0";
        } else {
            while (numero > 0) {
                numOctal = (numero % 8) + numOctal;
                numero = numero / 8;
            }
        }

        while (numOctal.length() < 32) {
            numOctal = "0" + numOctal;
        }

        System.out.println("Numero en base 8: " + numOctal);
    }


    private static void base8ADecimal() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Dame el numero en base 8 para convertirlo a decimal:");
        String octal = scanner.next();
        int decimal = 0;

        for (int i = 0; i < octal.length(); i++) {
            char digito = octal.charAt(octal.length() - 1 - i);
            if (digito >= '0' && digito <= '7') {
                decimal += (digito - '0') * Math.pow(8, i);
            } else {
                System.out.println("Error: el número no es válido en base 8.");
                return;
            }
        }

        System.out.println("Numero en decimal: " + decimal);
    }
}

