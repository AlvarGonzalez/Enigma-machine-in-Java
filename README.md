# Enigma machine in Java
Small implementation of the Enigma machine in Java programming language.
The implementation includes a unique directory with all necessary files to emulate the machine.

##Introduction: the Enigma machine
It is well known the role this electromechanical machine had during WW2: it was the main German encrypting method during the war, and Enigma was saw by the own Germans as unbreakable due to the powerful cypher system it had. The Enigma machine made use of a little set of components to achieve that. Such components were: three rotors, a plugboard, and a reflector. The rest of the components is not of interest to emulate Enigma since it has nothing to do with ciphering.

### The plugboard
This was the first step to achieve encryption. Once a letter was pressed on the keyboard, electrical signal passed trough this component. Its functioning is simple: the plugboard connects ten pair of letters with cables (which, of course, were put into the plugs). If a pair of letters were connected, they were swapped over; otherwise, it would not suffer changes. For example, if the connections were AW, UI, if a A was pressed, Enigma would process it as a W, and if a O was pressed, it was processed as itself. This component, even with its simplicity, was the strongest of Enigma, since it allowed to have a total of $\frac{26!}{6!10!2^{10}}$ possible combinations.

### The rotors
This pieces is the most intricate of the Enigma components. They worked as a modern version of the concentric discs of the Caesar cipher, with the addition of scrambling the entire alphabet. The greatest strength of the rotors were the capacity to move while the encryption continues. Since they were made in Germany, the rotors had 26 letters per side, which translated into 26 initial positions. Enigma had three of them, but there were a total of five (or eight, in the German navy) rotors to pick. This allowed to have 60 possible choices of rotors, and $26^3$ possible initial positions. The rotors were disposed in a parallel way, so the electrical signal passed trough them all before going to the next component. Also, the rotors simulated a "clock movement": that is, the right rotor needed to give a full rotation in order to the middle rotor move one position, and the middle rotor needed to give a full rotation to make the left rotor to move. But this has a small detail which deserves analysis.

### The double-step mechanism
To achieve their characteristic movement, the rotors had a notch with them. That allows to block the pawl which makes the rotors to move, making possible the clock-like mechanism. However, there is a special case in the middle rotor: if it only moves once every 26 iterations, then when it exposes its notch it will keep exposing it during 26 iterations, which would imply the left rotor to move, which in undesired. In a clock, this is equivalent to say that if we reach a special minute, the seconds and the hour advances al the same speed. Preposterous, and in the case of Enigma, dangerous. To remove that problem, Enigma executes a double rotation when the notch of the middle rotor is exposed. This detail is crucial to have a proper emulator of the Enigma machine.

### The reflector
Once the signal has passed trough the rotors, it achieves the reflector. Here, the only thing the signal do is to go back via a u-turn, changing the letter again in the process. A consequence of this is that a letter cannot encrypt as itself with an Enigma machine. That gave the British a strong hint to break Enigma.

###Summary of the path of the Enigma machine functioning
When a letter is pressed, it passes first trough the plugboard, then it goes trough the rotors from right to left, reflects, go back trough the reflectors again, and finally passes again by the plugboard, and whatever the exit is, that is the encrypted letter. To get a deeper understanding of how this legendary machine works, I highly recommend [the Numberphile video on Enigma](https://www.youtube.com/watch?v=G2_Q9FoD-oQ).

##Configurations of the Enigma
Of course, it is not possible to send and receive Enigma messages without knowing the proper configuration. To achieve this, three things were required: the choice and order of rotors (Walzenlage), the rotors initial positions (Ringstellung), and the connections made in the plugboard (Steckerverbindungen). This information was given to German officers in a [paper sheet](https://www.ciphermachinesandcryptology.com/img/enigma/hires-wehrmachtkey-stab.jpg), plus a list of four keys to identify the configuration used during a message. All of this details are emulated in the program, by manual configuration of the Enigma.

## Instructions to use
Only requisite is have Java installed.
Once downloaded the files, execute the following commands in terminal:
```java
javac *.java
java Main
```
Now the program has been initiated and it is possible to configure Enigma. To configurate Enigma, the Walzenlage, Ringstellung and Steckerverbindungen must be entered by the console, in that order. For example:
```java
// Walzenlage:
IV
V
I 

// Ringstellung
21
15
16

// Steckerverbindungen
KL
IT
FQ
HY
XC
NP
VZ
JB
SE
OG
```

and then the encryption process is initiated. In this stage, the only thing the user must do is enter the letter (always in uppercase; otherwise it is not valid) and press the Enter key, so the result of the encryption will appear in the console. Then repeat that all the desired times, and kill the process when finished.
