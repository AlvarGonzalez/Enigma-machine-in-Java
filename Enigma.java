import java.util.Scanner;

public class Enigma implements Component {
    public static final int NUMBER_OF_ROTORS = 3;
    public Rotor[] rotors = new Rotor[NUMBER_OF_ROTORS];
    private Reflector reflector;
    private Plugboard plugboard;

    public Enigma() {
        int i;
        Scanner scanner = new Scanner(System.in);
        boolean errorInWalzenlage = false;
        boolean errorInRingstellung = false;

        reflector = new Reflector();

        System.out.println("Walzenlage:");
        for (i = 0; i < NUMBER_OF_ROTORS; i++) {
            do {
                errorInWalzenlage = false;
                String candidateRotorNumber = scanner.nextLine();
                String candidateOrientation = scanner.nextLine();
                try {
                    Rotor.RotorNumber rotorNumber = Enum.valueOf(Rotor.RotorNumber.class, candidateRotorNumber);
                    Rotor.Orientation orientation = Enum.valueOf(Rotor.Orientation.class, candidateOrientation);
                    rotors[i] = new Rotor(rotorNumber, orientation);
                }
                catch (IllegalArgumentException e) {
                    errorInWalzenlage = true;
                    System.err.println("Invalid orientation or rotor number.");
                }
            } while (errorInWalzenlage);
        }
        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println("Ringstellung:");
        for (i = 0; i < NUMBER_OF_ROTORS; i++) {
            do {
                errorInRingstellung = false;
                try {
                    int initialPosition = Integer.parseInt(scanner.nextLine());
                    if (initialPosition > Rotor.ROTOR_SIZE || initialPosition < 1) {
                        errorInRingstellung = true;
                        System.out.println("Invalid initial position.");
                    }
                    rotors[i].rotate(initialPosition - 1);
                }
                catch (Exception e) {
                    errorInRingstellung = true;
                    System.err.println("Invalid initial position.");
                }
            } while (errorInRingstellung);
        }
        System.out.print("\033[H\033[2J");
        System.out.flush();


        System.out.println("Steckerverbindungen:");
        StringBuilder connections = new StringBuilder();
        for (i = 0; i < Plugboard.NUMBER_OF_PLUGS; i++) {
            String newConnection = scanner.nextLine();
            try {
                connections.append(newConnection);
                repeatedCharIn(connections);
                validConnection(newConnection);
            }
            catch (IllegalArgumentException e) {
                i--;
                System.out.println(e.getMessage());
                connections.delete(connections.length() - newConnection.length(), connections.length());
            }
        }
        
        for (i = 2; i < connections.length(); i = i + 3) {
            connections.insert(i, " ");
        }
        String finalConnections = connections.toString();
        plugboard = new Plugboard(finalConnections);
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private boolean repeatedCharIn(StringBuilder candidate) {
        int i, j;

        for (i = 0; i < (candidate.length() - 1); i++) {
            for (j = i + 1; j < candidate.length(); j++) {
                if (candidate.charAt(i) == candidate.charAt(j)) {
                    throw new IllegalArgumentException("Invalid string: contains repetitions.");
                }
            }
        }

        return false;
    }

    private boolean validConnection(String connection) {
        return validConnectionLength(connection) && validCharacter(connection.charAt(0)) &&
               validCharacter(connection.charAt(1));
    }

    private boolean validConnectionLength(String connection) {
        if (connection.length() == 2) {
            return true;
        }
        else {
            throw new IllegalArgumentException("Invalid connection: inappropriate length.");
        }
    }

    private boolean validCharacter(char candidate) {
        if ((int)candidate < MINIMUM_VALUE_ACCEPTED || (int)candidate > MAXIMUM_VALUE_ACCEPTED) {
            throw new IllegalArgumentException("Invalid character: out of accepted range.");
        }
        else {
            return true;
        }
    }

    @Override
    public char encrypt(char character) {
        if (validCharacter(character)) {
            character = plugboard.encrypt(character);

            character = rotors[2].encrypt(character);
            character = rotors[1].encrypt(character);
            character = rotors[0].encrypt(character);

            character = reflector.encrypt(character);

            character = rotors[0].decrypt(character);
            character = rotors[1].decrypt(character);
            character = rotors[2].decrypt(character);

            character = plugboard.encrypt(character);
        }

        return character;
    }

    @Override
    public String toString() {
        System.out.print(reflector);
        System.out.print(plugboard);
        System.out.print(rotors[0]);
        System.out.print(rotors[1]);
        System.out.print(rotors[2]);

        return "";
    }
}