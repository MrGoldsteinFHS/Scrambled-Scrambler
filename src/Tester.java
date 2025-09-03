import java.util.ArrayList;

public class Tester {
    public static void main(String[] args) {
        System.out.println("TAN -> "+ Scrambler.scrambleWord("TAN")); //TNA
        System.out.println("ABRACADABRA -> "+ Scrambler.scrambleWord("ABRACADABRA")); //BARCADABARA
        System.out.println("WHOA -> "+ Scrambler.scrambleWord("WHOA")); //WHOA
        System.out.println("AARDVARK -> "+ Scrambler.scrambleWord("AARDVARK")); //ARADVRAK
        System.out.println("EGGS -> "+ Scrambler.scrambleWord("EGGS")); //EGGS
        System.out.println("A -> "+ Scrambler.scrambleWord("A")); //A
        System.out.println("  -> " + Scrambler.scrambleWord("")); //


        ArrayList<String> words = new ArrayList<String>();
        words.add("TAN");
        words.add("ABRACADABRA");
        words.add("WHOA");
        words.add("AARDVARK");
        words.add("EGGS");
        words.add("A");
        words.add("");

        System.out.println(words);
        Scrambler.scrambleOrRemove(words);
        System.out.println(words);
    }
}
