package algorithms.maze;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MazeExerciseTest {
    private int[][] originalMaze;
    private int[][] originalPath;

    @BeforeEach
    void setUp() {
        originalMaze = MazeExercise.maze;
        originalPath = MazeExercise.path;
        MazeExercise.maze = Arrays.stream(originalMaze).map(int[]::clone).toArray(int[][]::new);
        MazeExercise.path = new int[MazeExercise.N][MazeExercise.N];
    }

    @AfterEach
    void tearDown() {
        MazeExercise.maze = originalMaze;
        MazeExercise.path = originalPath;
    }

    @Test
    void solvesExampleAndRemovesDeadEndFromPath() {
        assertTrue(MazeExercise.solveMaze(0, 0));

        assertEquals(1, MazeExercise.path[0][0]);
        assertEquals(1, MazeExercise.path[5][5]);
        assertEquals(0, MazeExercise.path[3][3], "Blindgyden skal fjernes fra stien");
        assertEquals(0, MazeExercise.path[0][2], "Søgningen stopper ved første løsning");
        assertArrayEquals(originalMaze, MazeExercise.maze, "Labyrinten må ikke ændres");
        assertContinuousPath();
    }

    @Test
    void canMoveUpAndLeftWhenRequired() {
        MazeExercise.maze = new int[][]{
                {1, 0, 1, 1, 1, 0},
                {1, 0, 1, 0, 1, 0},
                {1, 1, 1, 0, 1, 0},
                {0, 0, 0, 1, 1, 0},
                {0, 0, 0, 1, 0, 0},
                {0, 0, 0, 1, 1, 1}
        };

        assertTrue(MazeExercise.solveMaze(0, 0));
        assertEquals(1, MazeExercise.path[1][2], "Ruten skal gå op her");
        assertEquals(1, MazeExercise.path[3][3], "Ruten skal gå til venstre her");
        assertContinuousPath();
    }

    @Test
    void returnsFalseAndClearsPathWhenGoalIsBlocked() {
        MazeExercise.maze[5][5] = 0;

        assertFalse(MazeExercise.solveMaze(0, 0));
        assertEmptyPath();
    }

    @Test
    void handlesCyclesWithoutRevisitingCurrentPath() {
        MazeExercise.maze = new int[MazeExercise.N][MazeExercise.N];
        MazeExercise.maze[0][0] = 1;
        MazeExercise.maze[0][1] = 1;
        MazeExercise.maze[1][0] = 1;
        MazeExercise.maze[1][1] = 1;
        MazeExercise.maze[5][5] = 1;

        assertFalse(MazeExercise.solveMaze(0, 0));
        assertEmptyPath();
    }

    @Test
    void rejectsBlockedStartAndOutOfBoundsCoordinates() {
        MazeExercise.maze[0][0] = 0;

        assertFalse(MazeExercise.solveMaze(0, 0));
        assertFalse(MazeExercise.solveMaze(-1, 0));
        assertFalse(MazeExercise.solveMaze(0, -1));
        assertFalse(MazeExercise.solveMaze(MazeExercise.N, 0));
        assertFalse(MazeExercise.solveMaze(0, MazeExercise.N));
        assertEmptyPath();
    }

    @Test
    void recognisesGoalMarkedWithThree() {
        MazeExercise.maze[3][3] = 3;

        assertTrue(MazeExercise.solveMaze(0, 0));
        assertEquals(1, MazeExercise.path[3][3], "Målet skal være en del af stien");
        assertEquals(0, MazeExercise.path[5][5]);
    }

    private void assertEmptyPath() {
        for (int[] row : MazeExercise.path) {
            assertArrayEquals(new int[MazeExercise.N], row);
        }
    }

    private void assertContinuousPath() {
        for (int row = 0; row < MazeExercise.N; row++) {
            for (int col = 0; col < MazeExercise.N; col++) {
                if (MazeExercise.path[row][col] == 0) {
                    continue;
                }

                assertEquals(1, MazeExercise.maze[row][col], "Stien må ikke gå gennem mure");
                int neighbours = 0;
                if (row > 0) neighbours += MazeExercise.path[row - 1][col];
                if (row < MazeExercise.N - 1) neighbours += MazeExercise.path[row + 1][col];
                if (col > 0) neighbours += MazeExercise.path[row][col - 1];
                if (col < MazeExercise.N - 1) neighbours += MazeExercise.path[row][col + 1];

                boolean endpoint = (row == 0 && col == 0)
                        || (row == MazeExercise.N - 1 && col == MazeExercise.N - 1);
                assertEquals(endpoint ? 1 : 2, neighbours, "Stien skal hænge sammen uden forgreninger");
            }
        }
    }
}
