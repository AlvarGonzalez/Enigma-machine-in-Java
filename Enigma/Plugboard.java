public class Plugboard implements Component {
    public static final int NUMBER_OF_PLUGS = 10;
    private char[][] matrix = new char[2][NUMBER_OF_PLUGS];

    public Plugboard(String connections) {
        int i;
        String[] splitedConnections = connections.split("\\s+");

        for (i = 0; i < NUMBER_OF_PLUGS; i++) {
            matrix[0][i] = splitedConnections[i].charAt(0);
            matrix[1][i] = splitedConnections[i].charAt(1);
        }
    }

    @Override
    public char encrypt(char character) {
        int i;

        for (i = 0; i < NUMBER_OF_PLUGS; i++) {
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
            for (j = 0; j < NUMBER_OF_PLUGS; j++) {
                System.out.printf("%c", matrix[i][j]);
            }
            System.out.printf("\n");
        }

        return "";
    }
}