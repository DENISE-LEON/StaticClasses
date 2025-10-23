package com.pluralsight;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.stream.Collectors;

public class NameFormatter {


    //private constructor
    private NameFormatter() {

    }

    public static String format (String firstName, String lastName) {
        return lastName + firstName;
    }

    public static String format (String prefix, String firstName, String middleName, String lastName, String suffix) {
        return lastName + firstName + middleName + suffix;
    }

    public static String format (String fullName    ) {
        String[] nameSplit = fullNameSplit(fullName);

        return Arrays.stream(nameSplit)
                .filter(s -> s !=null)
                .collect(Collectors.joining(" "));

    }

    //splitter method
    public static String[] fullNameSplit(String fullName) {
        int spacePoint1 = fullName.indexOf(" ");
        int spacePoint2 = fullName.indexOf(" ", spacePoint1 +1);

        String part1 = fullName.substring(0, spacePoint1);

        String midName;
        if (spacePoint1 == spacePoint2) {
            midName = null;
        } else {
            midName = fullName.substring(spacePoint1 +1, spacePoint2).trim().replaceAll("\\s+", " ");
        }

        String prefix;
        String firstName;
        if (part1.contains(".")) {
            int dotPoint = part1.indexOf(".");
            prefix = part1.substring(0, dotPoint).trim().replaceAll("\\s+", " ");
            firstName = part1.substring(dotPoint +1, spacePoint1).trim().replaceAll("\\s+", " ");
        } else {
            prefix = null;
            firstName = fullName.substring(0,spacePoint1).trim().replaceAll("\\s+", " ");
        }
        String part2 = fullName.substring(spacePoint2 +1, fullName.length() );

        String lastName;
        String suffix;
        if (part2.contains(",")) {
            int commaPoint = part2.indexOf(",");
            suffix = part2.substring(commaPoint +1, fullName.length());
            lastName = part2.substring(0, commaPoint);
        } else {
            suffix = null;
            lastName = fullName.substring(spacePoint2 +1, fullName.length() );
        }
        return new String[] {prefix, firstName, midName, lastName, suffix};
    }


        //split the govt names (assume there no prefix or suffix)
        //use if statements (if contains . & if contains ,)
        //0 - space 1: use if witg . to determine if has prefix
        //space point 2 till end: use if , to determine if has suffix
        /*
        pseudo
        middle name
        String part1 = fullName.substring(0, spacePoint1);
        String midName
        if (spacePoint2 == spacePoint1) {
           midName = null;
       }
       else {
           midName = fullName.substring(spacePoint1 +1, spacePoint2 ).trim().replaceAll("\\s+", " ");
           String p2 = fullName substring (space point 2, fullname length)

        if part1 contains .:
        int dotPoint index of (.)
        prefix = part1.substring(0, dot)
        firstname = (dot +1, spacePoint1)

        else
        first name = full name sub (0, spacept1)


        if part2 contains ,:
        int commaPoint index of (,)
        suffix = part1 substring(commapt +1, fullname length)
        last name = (spacept 2 +1, commapt -1)

        else
        last name = String lastName = fullName.substring(spacePoint2 +1, fullName.length() );


         */
}
