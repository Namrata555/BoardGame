import java.util.Random;

public class TicTacToe {

    static char playerSymbol;
    static char computerSymbol;
    static char currentPlayer;

    public static void main(String[] args) {
        tossAndAssignSymbols();
        displayTossResult();
    }

    static void tossAndAssignSymbols() {
        Random random = new Random();

        int toss = random.nextInt(2);

        if (toss == 0) {
            playerSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = playerSymbol;
        } else {
            playerSymbol = 'O';
            computerSymbol = 'X';
            currentPlayer = computerSymbol;
        }
    }

    static void displayTossResult() {
        System.out.println("Player Symbol : " + playerSymbol);
        System.out.println("Computer Symbol : " + computerSymbol);
        System.out.println("First Turn : " + currentPlayer);
    }
}