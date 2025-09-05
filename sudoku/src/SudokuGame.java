import model.Board;
import service.GameService;
import ui.Menu;

public class SudokuGame {
    public static void main(String[] args) {
        Board board = new Board();

        for (int i = 0; i + 2 < args.length; i += 3) {
            int row = Integer.parseInt(args[i]);
            int col = Integer.parseInt(args[i + 1]);
            int value = Integer.parseInt(args[i + 2]);
            if (row >= 0 && row < Board.SIZE && col >= 0 && col < Board.SIZE && value >= 1 && value <= 9) {
                board.getBoard()[row][col] = value;
                board.getFixed()[row][col] = true;
            }
        }

        GameService service = new GameService(board);
        Menu menu = new Menu(service);
        menu.show();
    }
}
