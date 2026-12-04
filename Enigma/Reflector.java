public class Reflector implements Component {
    public static final int REFLECTOR_SIZE = 13;
    private char[][] matrix = new char[2][REFLECTOR_SIZE];

    public Reflector() {
        matrix[0][0] = 'Q'; matrix[1][0] = 'A';
        matrix[0][1] = 'W'; matrix[1][1] = 'S';
        matrix[0][2] = 'E'; matrix[1][2] = 'D';
        matrix[0][3] = 'R'; matrix[1][3] = 'F';
        matrix[0][4] = 'T'; matrix[1][4] = 'G';
        matrix[0][5] = 'Y'; matrix[1][5] = 'H';
        matrix[0][6] = 'U'; matrix[1][6] = 'J';
        matrix[0][7] = 'I'; matrix[1][7] = 'K';
        matrix[0][8] = 'O'; matrix[1][8] = 'L';
        matrix[0][9] = 'P'; matrix[1][9] = 'M';
        matrix[0][10] = 'Z'; matrix[1][10] = 'V';
        matrix[0][11] = 'X'; matrix[1][11] = 'B';
        matrix[0][12] = 'C'; matrix[1][12] = 'N';
    }

    @Override
    public char encrypt(char character) {
        int i;

        for (i = 0; i < REFLECTOR_SIZE; i++) {
            if (character == matrix[0][i]) {
                return matrix[1][i];
            }
            else if (character == matrix[1][i]) {
                return matrix[0][i];
            }
        }

        return character;
    }

    @Override
    public String toString() {
        int i, j;

        for (i = 0; i < 2; i++) {
            for (j = 0; j < REFLECTOR_SIZE; j++) {
                System.out.printf("%c", matrix[i][j]);
            }
            System.out.printf("\n");
        }

        return "";
    }
}