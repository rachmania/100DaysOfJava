package com.onehundreddays.phaseOne;

public class DaySeven {
    //  'if' / 'else if' / 'else' branching with a grade classifier
    public static void main(String[] args) {
        byte score = 89;
        //  ---- if statements ----
        if(score >= 90) {
            System.out.println("Grade: A");
        }
        //  ---- else-if statements ----
        else if(score >= 80 && score < 90) {
            System.out.println("Grade: B");
        }
        else if(score >= 70 && score < 79) {
            System.out.println("Grade: C");
        }
        else if(score >= 60 && score < 70) {
            System.out.println("Grade: D");
        }
        //  ---- else ----
        else {
            System.out.println("Flunk out now, avoid the rush!");
        }
    }
}
