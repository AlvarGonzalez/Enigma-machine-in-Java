public class Rotor implements Component {
    public static final int ROTOR_SIZE = 26;
    private char[][] matrix = new char[2][ROTOR_SIZE];
    private final int notchPosition;
    private final RotorNumber rotorNumber;
    private final Orientation orientation;
    private int keyForRotation;

    public enum RotorNumber {
        I, II, III, IV, V
    }

    public enum Orientation {
        FORWARD,
        BACKWARD
    }

    public Rotor(RotorNumber rotorNumber, Orientation orientation) {
        int i, forwardWiring, backwardWiring;

        if (orientation == Orientation.FORWARD) {
            forwardWiring = 0;
            backwardWiring = 1;
        }
        else {
            backwardWiring = 0;
            forwardWiring = 1;
        }

        for (i = 0; i < ROTOR_SIZE; i++) {
            matrix[forwardWiring][i] = (char) (i + MINIMUM_VALUE_ACCEPTED);
        }

        switch (rotorNumber) {
            case I:
                matrix[backwardWiring][0] = 'M';
                matrix[backwardWiring][1] = 'Q';
                matrix[backwardWiring][2] = 'I';
                matrix[backwardWiring][3] = 'T';
                matrix[backwardWiring][4] = 'U';
                matrix[backwardWiring][5] = 'B';
                matrix[backwardWiring][6] = 'E';
                matrix[backwardWiring][7] = 'K';
                matrix[backwardWiring][8] = 'F';
                matrix[backwardWiring][9] = 'O';
                matrix[backwardWiring][10] = 'P';
                matrix[backwardWiring][11] = 'S';
                matrix[backwardWiring][12] = 'W';
                matrix[backwardWiring][13] = 'N';
                matrix[backwardWiring][14] = 'Y';
                matrix[backwardWiring][15] = 'C';
                matrix[backwardWiring][16] = 'A';
                matrix[backwardWiring][17] = 'R';
                matrix[backwardWiring][18] = 'D';
                matrix[backwardWiring][19] = 'Z';
                matrix[backwardWiring][20] = 'X';
                matrix[backwardWiring][21] = 'V';
                matrix[backwardWiring][22] = 'L';
                matrix[backwardWiring][23] = 'J';
                matrix[backwardWiring][24] = 'H';
                matrix[backwardWiring][25] = 'G';
                notchPosition = 7;
                break;
            case II:
                matrix[backwardWiring][0] = 'R';
                matrix[backwardWiring][1] = 'N';
                matrix[backwardWiring][2] = 'B';
                matrix[backwardWiring][3] = 'S';
                matrix[backwardWiring][4] = 'G';
                matrix[backwardWiring][5] = 'P';
                matrix[backwardWiring][6] = 'Z';
                matrix[backwardWiring][7] = 'H';
                matrix[backwardWiring][8] = 'O';
                matrix[backwardWiring][9] = 'C';
                matrix[backwardWiring][10] = 'J';
                matrix[backwardWiring][11] = 'U';
                matrix[backwardWiring][12] = 'Q';
                matrix[backwardWiring][13] = 'M';
                matrix[backwardWiring][14] = 'W';
                matrix[backwardWiring][15] = 'E';
                matrix[backwardWiring][16] = 'D';
                matrix[backwardWiring][17] = 'A';
                matrix[backwardWiring][18] = 'X';
                matrix[backwardWiring][19] = 'F';
                matrix[backwardWiring][20] = 'L';
                matrix[backwardWiring][21] = 'T';
                matrix[backwardWiring][22] = 'V';
                matrix[backwardWiring][23] = 'Y';
                matrix[backwardWiring][24] = 'I';
                matrix[backwardWiring][25] = 'K';
                notchPosition = 13;
                break;
            case III:
                matrix[backwardWiring][0] = 'I';
                matrix[backwardWiring][1] = 'N';
                matrix[backwardWiring][2] = 'E';
                matrix[backwardWiring][3] = 'G';
                matrix[backwardWiring][4] = 'U';
                matrix[backwardWiring][5] = 'C';
                matrix[backwardWiring][6] = 'X';
                matrix[backwardWiring][7] = 'L';
                matrix[backwardWiring][8] = 'T';
                matrix[backwardWiring][9] = 'K';
                matrix[backwardWiring][10] = 'O';
                matrix[backwardWiring][11] = 'F';
                matrix[backwardWiring][12] = 'A';
                matrix[backwardWiring][13] = 'R';
                matrix[backwardWiring][14] = 'W';
                matrix[backwardWiring][15] = 'Q';
                matrix[backwardWiring][16] = 'M';
                matrix[backwardWiring][17] = 'P';
                matrix[backwardWiring][18] = 'D';
                matrix[backwardWiring][19] = 'S';
                matrix[backwardWiring][20] = 'Z';
                matrix[backwardWiring][21] = 'H';
                matrix[backwardWiring][22] = 'B';
                matrix[backwardWiring][23] = 'Y';
                matrix[backwardWiring][24] = 'J';
                matrix[backwardWiring][25] = 'V';
                notchPosition = 23;
                break;
            case IV:
                matrix[backwardWiring][0] = 'W';
                matrix[backwardWiring][1] = 'C';
                matrix[backwardWiring][2] = 'Z';
                matrix[backwardWiring][3] = 'A';
                matrix[backwardWiring][4] = 'G';
                matrix[backwardWiring][5] = 'I';
                matrix[backwardWiring][6] = 'J';
                matrix[backwardWiring][7] = 'O';
                matrix[backwardWiring][8] = 'E';
                matrix[backwardWiring][9] = 'U';
                matrix[backwardWiring][10] = 'N';
                matrix[backwardWiring][11] = 'Y';
                matrix[backwardWiring][12] = 'R';
                matrix[backwardWiring][13] = 'V';
                matrix[backwardWiring][14] = 'M';
                matrix[backwardWiring][15] = 'P';
                matrix[backwardWiring][16] = 'D';
                matrix[backwardWiring][17] = 'X';
                matrix[backwardWiring][18] = 'B';
                matrix[backwardWiring][19] = 'S';
                matrix[backwardWiring][20] = 'T';
                matrix[backwardWiring][21] = 'F';
                matrix[backwardWiring][22] = 'H';
                matrix[backwardWiring][23] = 'Q';
                matrix[backwardWiring][24] = 'L';
                matrix[backwardWiring][25] = 'K';
                notchPosition = 2;
                break;
            case V:
                matrix[backwardWiring][0] = 'Z';
                matrix[backwardWiring][1] = 'K';
                matrix[backwardWiring][2] = 'R';
                matrix[backwardWiring][3] = 'O';
                matrix[backwardWiring][4] = 'Y';
                matrix[backwardWiring][5] = 'J';
                matrix[backwardWiring][6] = 'P';
                matrix[backwardWiring][7] = 'D';
                matrix[backwardWiring][8] = 'L';
                matrix[backwardWiring][9] = 'T';
                matrix[backwardWiring][10] = 'B';
                matrix[backwardWiring][11] = 'A';
                matrix[backwardWiring][12] = 'I';
                matrix[backwardWiring][13] = 'C';
                matrix[backwardWiring][14] = 'H';
                matrix[backwardWiring][15] = 'S';
                matrix[backwardWiring][16] = 'W';
                matrix[backwardWiring][17] = 'E';
                matrix[backwardWiring][18] = 'U';
                matrix[backwardWiring][19] = 'F';
                matrix[backwardWiring][20] = 'Q';
                matrix[backwardWiring][21] = 'G';
                matrix[backwardWiring][22] = 'V';
                matrix[backwardWiring][23] = 'X';
                matrix[backwardWiring][24] = 'N';
                matrix[backwardWiring][25] = 'M';
                notchPosition = 11;
                break;
            default:
                notchPosition = -1;
        }

        this.keyForRotation = 0;
        this.rotorNumber = rotorNumber;
        this.orientation = orientation;
    }

    public void rotate(int position) {
        keyForRotation = (keyForRotation + position) % ROTOR_SIZE;
    }

    public boolean notchIsAligned() {
        return keyForRotation == notchPosition;
    }

    @Override
    public char encrypt(char character) {
        if (orientation == Orientation.FORWARD) {
            return encryptWithForwardWiring(character);
        }
        else {
            return encryptWithBackwardWiring(character);
        }
    }

    private char encryptWithForwardWiring(char character) {
        return matrix[1][((int)character - MINIMUM_VALUE_ACCEPTED + keyForRotation) % ROTOR_SIZE];
    }

    private char encryptWithBackwardWiring(char character) {
        return matrix[0][((int)character - MINIMUM_VALUE_ACCEPTED + keyForRotation) % ROTOR_SIZE];
    }

    public char decrypt(char character) {
        if (orientation == Orientation.FORWARD) {
            return decryptWithForwardWiring(character);
        }
        else {
            return decryptWithBackwardWiring(character);
        }
    }

    private char decryptWithForwardWiring(char character) {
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

    private char decryptWithBackwardWiring(char character) {
        int i;

        for (i = 0; i < ROTOR_SIZE; i++) {
            if (character == matrix[0][i]) {
                if (i < keyForRotation) {
                    return matrix[1][i - keyForRotation + ROTOR_SIZE];
                }
                else {
                    return matrix[1][i - keyForRotation];
                }
            }
        }

        return character;
    }

    @Override
    public String toString() {
        int i;
        System.out.println(orientation);

        if (orientation == Orientation.FORWARD) {
            for (i = 0; i < ROTOR_SIZE; i++) {
                System.out.printf("%c <-> %c\n", 
                    matrix[0][i], matrix[1][(i + keyForRotation) % ROTOR_SIZE]);
            }
        }
        else {
            for (i = 0; i < ROTOR_SIZE; i++) {
                System.out.printf("%c <-> %c\n", 
                    matrix[0][(i + keyForRotation) % ROTOR_SIZE], matrix[1][i]);
            }
        }


        return "";
    }
}