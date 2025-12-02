import java.util.Scanner;

public class DAMMZ {
    static Scanner sc = new Scanner(System.in);
    static void main() {

        System.out.println("Cual es tu IBAN: ");
        String IBAN = sc.nextLine();
        System.out.println("Dime tu nombre : ");
        String nombre = sc.nextLine();
        System.out.println("Dime tu apellido : ");
        String apellido = sc.nextLine();
        CuentaBancaria cuenta1 = new CuentaBancaria(IBAN,nombre,apellido);
        int opcion;
        do {
            menu();
            opcion = Utils.validaInt();
            switch (opcion) {
                case 1 -> cuenta1.imprimirCuenta();
                case 2 -> {
                    System.out.println("Cuanto quieres ingresar? ");
                    float ingreso = Utils.validafloat();
                    cuenta1.ingreso(ingreso);
                }
                case 3 -> {
                    System.out.println("Cuanto quieres retirar? ");
                    float retirada = Utils.validafloat();
                    cuenta1.retirada(retirada);
                }

            }
        } while (opcion != 4);


    }
    public static void menu(){
        System.out.println("""
                1.Ver cuenta:
                2.Ingresar:
                3.Retirar
                4.Salir""");
    }
    }

