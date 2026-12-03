package esercizi;

public class ClockTest {
    public static void main(String[] args) {
        
    Clock myClock = new Clock();
    myClock.currentTime[0] = 114; /* ora corrente */
    myClock.currentTime[1] = 22; // minuti corrente
    myClock.displayPartOfDay();
    }
}
