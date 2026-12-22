package com.onehundreddays.phaseOne;

public class DayTwo {
    /**
     * Demonstrates primitive types (`int`, `double`, `boolean`, `char`) and `var` local type inference.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        //  ---- Integer Types (and their common uses) ----
        //  Byte: Raw binary data, I/O buffers, compact arrays
        byte myByte = 21;
        //  Short: Legacy/compact formats, tight memory arrays
        short myShort = -15751;
        //  Integer: Default choice for counts, indices, math, loop counters
        int myInt = 1592519258;
        //  Long: Large counts, timestamps, unique IDs
        long myLong = 4223372036854775808L;

        //  ---- Floating-Point Types (and their common uses) ----
        //  Float: Graphics, scientific calculations, memory-sensitive applications
        float myFloat = 3.14159f;
        //  Double: Default choice for decimal values, general-purpose floating-point arithmetic
        double myDouble = 2.718281828459045;

        //  ---- Boolean ----
        boolean myBoolean = true; // Represents a binary state (true/false)

        //  ---- Character ----
        char myChar = 'M'; // Represents a single character (16-bit Unicode)

        //  ---- 'var' type for Local Type Inference ----
        //  Local Variable Type Inference allows you to declare local variables (using the 'var' keyword)
        //  without having to explicitly state the type.
        var inferredInt = 42; // Inferred as int
        var inferredDouble = 3.14; // Inferred as double
        var inferredBoolean = false; // Inferred as boolean
        var inferredChar = 'A'; // Inferred as char
        var inferredString = "Hello, World!"; // Inferred as String

        //  ---- Primitive Types Demonstration ----
        System.out.println("Primitive Types Demonstration:");
        System.out.println("Byte: " + myByte);
        System.out.println("Short: " + myShort);
        System.out.println("Integer: " + myInt);
        System.out.println("Long: " + myLong);
        System.out.println("Float: " + myFloat);
        System.out.println("Double: " + myDouble);
        System.out.println("Boolean: " + myBoolean);
        System.out.println("Character: " + myChar);

        //  ---- Inferred Types Demonstration ----
        System.out.println("Inferred Types Demonstration:");
        System.out.println("Inferred Int: " + inferredInt);
        System.out.println("Inferred Double: " + inferredDouble);
        System.out.println("Inferred Boolean: " + inferredBoolean);
        System.out.println("Inferred Character: " + inferredChar);
        System.out.println("Inferred String: " + inferredString);
    }
}