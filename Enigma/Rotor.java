public class Rotor implements Component {
    public static final int ROTOR_SIZE = 26;
    private char[][] matrix = new char[2][ROTOR_SIZE];
    private final int notchPosition;
    private final RotorNumber rotorNumber;
    private int keyForRotation;

    public enum RotorNumber {
        I, II, III, IV, V
    }

    public Rotor(RotorNumber rotorNumber) {
        int i;

        for (i = 0; i < ROTOR_SIZE; i++) {
            matrix[0][i] = (char) (i + MINIMUM_VALUE_ACCEPTED);
        }

        switch (rotorNumber) {
            case I:
                matrix[1][0] = 'M';
                matrix[1][1] = 'Q';
                matrix[1][2] = 'I';
                matrix[1][3] = 'T';
                matrix[1][4] = 'U';
                matrix[1][5] = 'B';
                matrix[1][6] = 'E';
                matrix[1][7] = 'K';
                matrix[1][8] = 'F';
                matrix[1][9] = 'O';
                matrix[1][10] = 'P';
                matrix[1][11] = 'S';
                matrix[1][12] = 'W';
                matrix[1][13] = 'N';
                matrix[1][14] = 'Y';
                matrix[1][15] = 'C';
                matrix[1][16] = 'A';
                matrix[1][17] = 'R';
                matrix[1][18] = 'D';
                matrix[1][19] = 'Z';
                matrix[1][20] = 'X';
                matrix[1][21] = 'V';
                matrix[1][22] = 'L';
                matrix[1][23] = 'J';
                matrix[1][24] = 'H';
                matrix[1][25] = 'G';
                notchPosition = 7;
                break;
            case II:
                matrix[1][0] = 'R';
                matrix[1][1] = 'N';
                matrix[1][2] = 'B';
                matrix[1][3] = 'S';
                matrix[1][4] = 'G';
                matrix[1][5] = 'P';
                matrix[1][6] = 'Z';
                matrix[1][7] = 'H';
                matrix[1][8] = 'O';
                matrix[1][9] = 'C';
                matrix[1][10] = 'J';
                matrix[1][11] = 'U';
                matrix[1][12] = 'Q';
                matrix[1][13] = 'M';
                matrix[1][14] = 'W';
                matrix[1][15] = 'E';
                matrix[1][16] = 'D';
                matrix[1][17] = 'A';
                matrix[1][18] = 'X';
                matrix[1][19] = 'F';
                matrix[1][20] = 'L';
                matrix[1][21] = 'T';
                matrix[1][22] = 'V';
                matrix[1][23] = 'Y';
                matrix[1][24] = 'I';
                matrix[1][25] = 'K';
                notchPosition = 13;
                break;
            case III:
                matrix[1][0] = 'I';
                matrix[1][1] = 'N';
                matrix[1][2] = 'E';
                matrix[1][3] = 'G';
                matrix[1][4] = 'U';
                matrix[1][5] = 'C';
                matrix[1][6] = 'X';
                matrix[1][7] = 'L';
                matrix[1][8] = 'T';
                matrix[1][9] = 'K';
                matrix[1][10] = 'O';
                matrix[1][11] = 'F';
                matrix[1][12] = 'A';
                matrix[1][13] = 'R';
                matrix[1][14] = 'W';
                matrix[1][15] = 'Q';
                matrix[1][16] = 'M';
                matrix[1][17] = 'P';
                matrix[1][18] = 'D';
                matrix[1][19] = 'S';
                matrix[1][20] = 'Z';
                matrix[1][21] = 'H';
                matrix[1][22] = 'B';
                matrix[1][23] = 'Y';
                matrix[1][24] = 'J';
                matrix[1][25] = 'V';
                notchPosition = 23;
                break;
            case IV:
                matrix[1][0] = 'W';
                matrix[1][1] = 'C';
                matrix[1][2] = 'Z';
                matrix[1][3] = 'A';
                matrix[1][4] = 'G';
                matrix[1][5] = 'I';
                matrix[1][6] = 'J';
                matrix[1][7] = 'O';
                matrix[1][8] = 'E';
                matrix[1][9] = 'U';
                matrix[1][10] = 'N';
                matrix[1][11] = 'Y';
                matrix[1][12] = 'R';
                matrix[1][13] = 'V';
                matrix[1][14] = 'M';
                matrix[1][15] = 'P';
                matrix[1][16] = 'D';
                matrix[1][17] = 'X';
                matrix[1][18] = 'B';
                matrix[1][19] = 'S';
                matrix[1][20] = 'T';
                matrix[1][21] = 'F';
                matrix[1][22] = 'H';
                matrix[1][23] = 'Q';
                matrix[1][24] = 'L';
                matrix[1][25] = 'K';
                notchPosition = 2;
                break;
            case V:
                matrix[1][0] = 'Z';
                matrix[1][1] = 'K';
                matrix[1][2] = 'R';
                matrix[1][3] = 'O';
                matrix[1][4] = 'Y';
                matrix[1][5] = 'J';
                matrix[1][6] = 'P';
                matrix[1][7] = 'D';
                matrix[1][8] = 'L';
                matrix[1][9] = 'T';
                matrix[1][10] = 'B';
                matrix[1][11] = 'A';
                matrix[1][12] = 'I';
                matrix[1][13] = 'C';
                matrix[1][14] = 'H';
                matrix[1][15] = 'S';
                matrix[1][16] = 'W';
                matrix[1][17] = 'E';
                matrix[1][18] = 'U';
                matrix[1][19] = 'F';
                matrix[1][20] = 'Q';
                matrix[1][21] = 'G';
                matrix[1][22] = 'V';
                matrix[1][23] = 'X';
                matrix[1][24] = 'N';
                matrix[1][25] = 'M';
                notchPosition = 11;
                break;
            default:
                notchPosition = -1;
        }

        this.keyForRotation = 0;
        this.rotorNumber = rotorNumber;
    }

    public void rotate(int position) {
        keyForRotation = (keyForRotation + position) % ROTOR_SIZE;
    }

    public boolean notchIsAligned() {
        return keyForRotation == notchPosition;
    }

    @Override
    public char encrypt(char character) {
        return matrix[1][((int)character - MINIMUM_VALUE_ACCEPTED + keyForRotation) % ROTOR_SIZE];
    }

    public char decrypt(char character) {
        int i;

        for (i = 0; i < ROTOR_SIZE; i++) {
            if (character == matrix[1][i]) {
                if (i < keyForRotation) {
                    return matrix[0][i - keyForRotation + ROTOR_SIZE];
                }
                else {
                    return matrix[0][i - keyForRotation];
                }
            }
        }

        return character;
    }

    @Override
    public String toString() {
        int i;
        for (i = 0; i < ROTOR_SIZE; i++) {
            System.out.printf("%c <-> %c\n", 
                matrix[0][i], matrix[1][(i + keyForRotation) % ROTOR_SIZE]);
        }

        return "";
    }
}