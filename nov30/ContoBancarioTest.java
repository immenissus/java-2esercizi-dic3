package nov30;

public class ContoBancarioTest {

    public static void main(String[] args) {

        ContoBancario conto = new ContoBancario();

     
        conto.saldo = 1000.0;

        System.out.println("Saldo iniziale: "
                + conto.saldo + " euro");

   
        conto.versa(500.0);

        System.out.println("Versamento: 500.0 euro");
        System.out.println("Saldo aggiornato: "
                + conto.saldo + " euro");

        
        conto.preleva(200.0);

        System.out.println("Prelievo: 200.0 euro");
        System.out.println("Saldo aggiornato: "
                + conto.saldo + " euro");

        
        conto.calcolaInteressi(3.0);

        System.out.println("Saldo con interesse del 3%: "
                + conto.saldo + " euro");


        System.out.println("=====================================================================");
        ContoBancario conto2 = new ContoBancario();

     
        conto2.saldo = 2000.0;

        System.out.println("Saldo iniziale: "
                + conto2.saldo + " euro");

   
        conto2.versa(524.0);

        System.out.println("Versamento: 524.0 euro");
        System.out.println("Saldo aggiornato: "
                + conto2.saldo + " euro");

        
        conto2.preleva(300.22);

        System.out.println("Prelievo: 300.22 euro");
        System.out.println("Saldo aggiornato: "
                + conto2.saldo + " euro");

        
        conto2.calcolaInteressi(5.0);

        System.out.println("Saldo con interesse del 5%: "
                + conto2.saldo + " euro");
    }
}
