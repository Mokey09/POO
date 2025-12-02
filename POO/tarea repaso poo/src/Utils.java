import java.util.Scanner;
    public class Utils {
        static Scanner sc = new Scanner(System.in);
        public static int validaInt() {
            while (!sc.hasNextInt()) {
                System.out.println("Eso no es un número!");
                sc.next();
            }
            return sc.nextInt();
        }

        public static double validaDouble() {
            while (!sc.hasNextDouble()) {
                System.out.println("Eso no es un número!");
                sc.next();
            }
            return sc.nextDouble();
        }
        public static float validafloat() {
            while (!sc.hasNextFloat()) {
                System.out.println("Eso no es un número!");
                sc.next();
            }
            return sc.nextFloat();
        }
    }
