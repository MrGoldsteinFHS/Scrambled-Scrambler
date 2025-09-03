public class Tester {
    public static void main(String[] args) {
        System.out.println("TAN -> "+ Scrambler.scrambleWord("TAN")); //TNA
        System.out.println("ABRACADABRA -> "+ Scrambler.scrambleWord("ABRACADABRA")); //BARCADABARA
        System.out.println("WHOA -> "+ Scrambler.scrambleWord("WHOA")); //WHOA
        System.out.println("AARDVARK -> "+ Scrambler.scrambleWord("AARDVARK")); //ARADVRAK
        System.out.println("EGGS -> "+ Scrambler.scrambleWord("EGGS")); //EGGS
        System.out.println("A -> "+ Scrambler.scrambleWord("A")); //A
        System.out.println("  -> " + Scrambler.scrambleWord("")); //

    }
}
