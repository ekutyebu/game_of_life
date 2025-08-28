public class GameOfLife {
    private static final int SIZE = 5;
    private boolean[][] grid;

    public GameOfLife() {
        grid = new boolean[SIZE][SIZE];
    }

    public void initialize() {
        grid[1][2] = true;
        grid[2][3] = true;
        grid[3][1] = true;
        grid[3][2] = true;
        grid[3][3] = true;
    }

    public void printGrid() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.print(grid[i][j] ? "■ " : "□ ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private int countNeighbors(int row, int col) {
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0)
                    continue;
                int newRow = row + i;
                int newCol = col + j;
                if (newRow >= 0 && newRow < SIZE && newCol >= 0 && newCol < SIZE) {
                    if (grid[newRow][newCol])
                        count++;
                }
            }
        }
        return count;
    }

    public void nextGeneration() {
        boolean[][] newGrid = new boolean[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                int neighbors = countNeighbors(i, j);
                if (grid[i][j]) {
                    newGrid[i][j] = neighbors == 2 || neighbors == 3;
                } else {
                    newGrid[i][j] = neighbors == 3;
                }
            }
        }
        grid = newGrid;
    }

    public static void main(String[] args) {
        GameOfLife game = new GameOfLife();
        game.initialize();
        System.out.println("Initial Grid:");
        game.printGrid();

        for (int generation = 1; generation <= 3; generation++) {
            game.nextGeneration();
            System.out.println("Generation " + generation + ":");
            game.printGrid();
        }
    }
}