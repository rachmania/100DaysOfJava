package com.onehundreddays.phaseOne;

public class DayFive {
    //  'String' methods ('trim', 'substring', 'replace', 'equals' vs '==')
    public static void main(String[] args) {
        //  Create constant for 'Original string' label
        final String ORIG_STRING = "Original string: ";

        //  Create a new string object
        String stringOne = "   The rain in Spain falls mainly on the plain.   ";

        //  ---- Trim the string to remove leading and trailing whitespace ----
        String trimdString = stringOne.trim();
        //  Print the original and trimmed strings
        System.out.println(ORIG_STRING + "\"" + stringOne + "\"");
        System.out.println("Trimmed string: \"" + trimdString + "\"");
        //  Create a second string object
        String stringTwo = "What, is he dead? Sit you down, father; rest you.";

        //  ---- Generate a substring from the second string ----
        //  The substring starts from index 18 to the end of the string
        String subString = stringTwo.substring(18);
        //  Print the original and substring
        System.out.println(ORIG_STRING + "\"" + stringTwo + "\"");
        System.out.println("Substring: \"" + subString + "\"");

        //  ---- Replace one string with another ----
        //  Create a third string object
        String stringThree = "Dismayed not this our captains, Macbeth and Banquo?";
        //  Replace "Macbeth" with "Rachmania" in the third string
        String replacedString = stringThree.replace("Macbeth", "Menteith");
        //  Print the original and replaced strings
        System.out.println(ORIG_STRING + "\"" + stringThree + "\"");
        System.out.println("Replaced string: \"" + replacedString + "\"");

        //  ---- Evaluate two string using 'equals' ----
        //  Create fourth/fifth string objects
        String stringFour = "The English power is near, led on by Malcolm.";
        String stringFive = "The English pow'r is near, led on by Malcolm.";
        //  Print the original strings
        System.out.println(ORIG_STRING + "\"" + stringFour + "\"");
        System.out.println("New string: " + "\"" + stringFive + "\"");
        //  Compare the two strings using 'equals'
        boolean areStringsEqual = stringFour.equals(stringFive);

        // ---- Evaluate two strings using '==' ----
        //  Create sixth/seventh string objects
        String stringSix = "Near Birnam Wood Shall we well meet them.";
        String stringSeven = "Near Birnam Wood Shall well we meet them.";
        //  Print the original strings
        System.out.println(ORIG_STRING + "\"" + stringSix + "\"");
        System.out.println("New string: " + "\"" + stringSeven + "\"");
        //  Compare the two strings using '=='
        boolean areStringsSame = stringSix == stringSeven;
        System.out.println("Are the two strings identical? " + areStringsSame);
    }
}
