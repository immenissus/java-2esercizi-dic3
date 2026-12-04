package nov30;

public class ContoBancario {

    public double saldo;

    public void versa(double importo) {
        saldo = saldo + importo;
    }

    public void preleva(double importo) {
        if (importo > 0 && importo < saldo) {
            saldo = saldo - importo;
        } else {
            System.out.println("Prelievo non valido");
        }
    }

    
    public void calcolaInteressi(double percentuale) {
        saldo = saldo + (saldo * percentuale / 100);
    }
}

