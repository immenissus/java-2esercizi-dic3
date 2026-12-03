package esercizi;

public class Data {
    public int giorno = 0;
    public void mostraGiorno(){
        switch(giorno) {
            case 1:
                System.out.println("Oggi è Lunedi");
                break;
            
            case 2:
                System.out.println("Oggi è Martedi");
                break;

            case 3:
                System.out.println("Oggi è Mercoledi");
                break;

            case 4:
                System.out.println("Oggi è Giovedi");
                break;

            case 5:
                System.out.println("Oggi è Venerdi");
                break;

            case 6:
                System.out.println("Oggi è Sabato");
                break;

            case 7:
                System.out.println("Oggi è Domenica");
                break;

            default:
                System.out.println("Errore");
                
        }
    }
}
