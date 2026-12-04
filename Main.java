import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Enigma enigma = new Enigma();
        char letter;

        while (1 > 0) {
            try {
                letter = scanner.next().charAt(0);
                System.out.print("\033[H\033[2J");
                System.out.flush();
                letter = enigma.encrypt(letter);
                System.out.println(letter);
                enigma.rotors[2].rotate(1);
                if (enigma.rotors[2].notchIsAligned()) {
                    enigma.rotors[1].rotate(1);
                }
                if (enigma.rotors[1].notchIsAligned()) {
                    enigma.rotors[1].rotate(1);
                    enigma.rotors[0].rotate(1);
                }
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}