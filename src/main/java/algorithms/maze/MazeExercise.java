package algorithms.maze;

public class MazeExercise {
    static final int N = 6;

    static int[][] maze = {
            {1, 0, 1, 1, 1, 0},
            {1, 1, 1, 0, 1, 0},
            {0, 0, 1, 0, 1, 1},
            {0, 1, 1, 1, 0, 1},
            {0, 1, 0, 0, 0, 1},
            {0, 1, 1, 1, 1, 1}
    };

    static int[][] path = new int[N][N];

    public static void main(String[] args) {
        if (solveMaze(0, 0)) {
            printPath();
        } else {
            System.out.println("Ingen løsning fundet.");
        }
    }

    static boolean solveMaze(int row, int col) {
        // Stop, før vi forsøger at læse uden for arrayet.
        if (row < 0 || row >= N || col < 0 || col >= N) {
            return false;
        }

        // Kun gange (1) og et markeret mål (3) er gyldige felter.
        // Et felt på den aktuelle sti må ikke besøges igen.
        if ((maze[row][col] != 1 && maze[row][col] != 3) || path[row][col] == 1) {
            return false;
        }

        path[row][col] = 1;

        // Eksemplet har intet 3-tal, så nederste højre hjørne er også et mål.
        if (maze[row][col] == 3 || (row == N - 1 && col == N - 1)) {
            return true;
        }

        // Prøv ned, højre, op og venstre. Stop ved den første løsning.
        if (solveMaze(row + 1, col)
                || solveMaze(row, col + 1)
                || solveMaze(row - 1, col)
                || solveMaze(row, col - 1)) {
            return true;
        }

        // Ingen retning virkede: fortryd valget, og gå tilbage til forrige kald.
        path[row][col] = 0;
        return false;
    }

    static void printPath() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(path[i][j] + " ");
            }
            System.out.println();
        }
    }
}
