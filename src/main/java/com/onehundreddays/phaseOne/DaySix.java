package com.onehundreddays.phaseOne;

public class DaySix {
    //  Text blocks ('"""') and 'StringBuilder' for multi-line output
    public static void main(String[] args) {
        //  ---- Text blocks ----
        String textBlock = """
                The rain in Spain
                falls mainly
                on the plain.
                """;
        //  Print the text block to the console
        System.out.println("Text Block Output: \n" + textBlock);

        //  ---- StringBuilder ----
        //  Create a StringBuilder instance
        StringBuilder builder = new StringBuilder("Act 1, Scene 7 \n");
        builder.append("If it were done when 'tis done, then 'twere well\n" +
                "It were done quickly...\n");
        builder.append("Might be the be-all and the end-all here,\n" +
                "But here, upon this bank and shoal of time,\n" +
                "We’d jump the life to come.\n");
        //  Print the StringBuilder output to the console
        System.out.println("StringBuilder Output: \n" + builder.toString());
    }
}
