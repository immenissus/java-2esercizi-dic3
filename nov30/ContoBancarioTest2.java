package nov30;
public class ContoBancarioTest2 {
    
    public static void main(String[] args) {

        ContoBancario conto = new ContoBancario();

     
        conto.saldo = 2000.0;

        System.out.println("Saldo iniziale: "
                + conto.saldo + " euro");

   
        conto.versa(524.0);

        System.out.println("Versamento: 524.0 euro");
        System.out.println("Saldo aggiornato: "
                + conto.saldo + " euro");

        
        conto.preleva(300.22);

        System.out.println("Prelievo: 300.22 euro");
        System.out.println("Saldo aggiornato: "
                + conto.saldo + " euro");

        
        conto.calcolaInteressi(5.0);

        System.out.println("Saldo con interesse del 5%: "
                + conto.saldo + " euro");
    }
}
