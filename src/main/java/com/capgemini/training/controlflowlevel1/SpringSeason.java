package com.capgemini.training.controlflowlevel1;

/**
 * Takes month and day from the command line and checks for spring season.
 * Spring season is from March 20 to June 20.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class SpringSeason {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java SpringSeason <month> <day>");
            return;
        }

        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        boolean isSpring = (month == 3 && day >= 20)
                || month == 4
                || month == 5
                || (month == 6 && day <= 20);

        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
