import java.util.List;

public class Scrambler {
    /** Scrambles a given word.
     * @param word the word to be scrambled
     * @return the scrambled word (possibly equal to word)
     * Precondition: word is either an empty string or contains only uppercase letters.
     * Postcondition: the string returned was created from word as follows:
     *  - the word was scrambled, begining at the first letter and continuing from left to right
     *  - two consecutive letters consisting of "A" followed by a letter that was not "A" were swapped
     *  _ letters were swapped at most once
     */
    public static String scrambleWord(String word) {
        int index = 0;
        String newWord = "";
        while(index < word.length()) {
            if(word.charAt(index)=='A' && word.charAt(index+1) != 'A'){
                newWord += word.charAt(index+1) + 'A';
                index += 2;
            }else {
                newWord += word.charAt(index);
                index+=1;
            }
        }
        return newWord;
    }

    /** Modifies wordList by replacing each word with its scrambled
     * version, removing any words that are unchainged as a result of scrambling.
     * @param wordList the list of words
     * Precondition: wordList contains only non-null objects
     * Postcondition:
     *  - all words unchanged by scrambling have been removed from wordList
     *  - each of the remaining words have been replaced by its scrambled version
     *  - the relative ordering of the entries in wordList is the same as it was
     *    before the method was called
     */
    public static void scrambleOrRemove(List<String> wordList) {
        for(int i = wordList.size()-1; i >=0; i--) {
            String word = wordList.get(i);
            if(word.equals(scrambleWord(word))) {
                wordList.remove(i);
                i--;
            }
        }
    }


}
