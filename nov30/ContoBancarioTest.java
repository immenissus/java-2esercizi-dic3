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
    }
}
