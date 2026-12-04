package nov30;


import java.util.Scanner;

public class Contatti {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        StringBuilder nomeCognome = new StringBuilder(8);

        System.out.print("Inserisci il nome: ");
        String nome = input.nextLine();

        System.out.print("Inserisci il cognome: ");
        String cognome = input.nextLine();



        nomeCognome.append(nome);
        nomeCognome.append(" ");
        nomeCognome.append(cognome);

        
        System.out.print("Inserisci il numero di telefono: ");
        String telefono = input.nextLine();

        StringBuilder numeroTelefono = new StringBuilder(telefono);

      
         numeroTelefono.insert(6, "-");
        numeroTelefono.insert(3, "-");

      
        System.out.println("Nome e cognome: " + nomeCognome);
        System.out.println("Capacità: " + nomeCognome.capacity());
        System.out.println("Telefono: " + numeroTelefono);

        input.close();
    }
}
