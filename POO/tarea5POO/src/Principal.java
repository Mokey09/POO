import java.util.Scanner;

public class Principal{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        System.out.println("Dame el nuevo ISBN: ");
        String nuevoISBN = sc.nextLine();
        System.out.println("Dame el nuevo autor: ");
        String nuevoAutor = sc.nextLine();
        System.out.println("Dame el nuevo titulo: ");
        String nuevoTitulo = sc.nextLine();
        libro felipe = new libro(nuevoISBN  ,nuevoAutor,nuevoTitulo);

        felipe.VerInfoLibro();
    }


}