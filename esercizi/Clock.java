package esercizi;

public class Clock {
    
    
    public int[] currentTime = new int[2];
    

    public void displayPartOfDay(){
        int ore = currentTime[0] , minuti= currentTime[1];

        if (ore >= 6 && ore <=11){
            System.out.println("Mattina");
        }
        else if (ore >= 12 && ore <=17){
             System.out.println("Pomeriggio");
        }
        else if (ore >= 18 && ore <=22){
            System.out.println("Sera");
        }
        else if (ore <= 5 || (ore <=24 && ore >=23)){
            System.out.println("Notte");
        }
                        
                   
        else if (ore>= 25 || ore < 0 || minuti < 0 || minuti >=60){
             System.out.println("Errore");
             }
    }
}
