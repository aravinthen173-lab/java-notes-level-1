class String_methods {

    public static void main(String args[]) {

        // LENGTH : Returns the number of characters in the string.
        String name = "welcome";
        System.out.println("'" + name + "    -->     length = " + name.length());


        // TRIM : Removes leading and trailing spaces from the string.
        String name1 = "   hello    ";
        System.out.println("'" + name1 + "    -->     trim = " + name1.trim());


        // INDEXOF : Returns the index of the first occurrence of the specified character or substring.
        System.out.println("'" + name + "'" + "    -->     indexOf = " + name.indexOf("l"));


        // UPPERCASE : Converts all characters in the string to uppercase.
        System.out.println("'" + name + "    -->     UPPERCASE = " + name.toUpperCase());


        // LOWERCASE : Converts all characters in the string to lowercase.
        String name3 = "ARAVIND";
        System.out.println("'" + name3 + "    -->     LOWERCASE = " + name3.toLowerCase());


        // CHARAT : Returns the character at the specified index.
        System.out.println(name + "    -->     charAt = " + name.charAt(3));


        // EQUALS : Compares two strings for equality (case-sensitive).
        System.out.println(name + "  " + name3 + "    -->     Equals = " + name.equals(name3));


        // EQUALSIGNORECASE : Compares two strings for equality, ignoring case.
        String a = "welcome";
        String b = "WELCOME";
        System.out.println(a + "  " + b + "    -->     EqualsIgnoreCase = " + a.equalsIgnoreCase(b));


        // COMPARETO : Compares two strings lexicographically (case-sensitive).
        // COMPARETO :  -- RESULT IN FORM OF (0 AND 1) 
        // [0 -- TRUE] 
        // [ >0 REPRESENT IN +VE  VALUE]
        // [ <0 REPRESENT IN -VE  VALUE]
        System.out.println(name + "  " + name3 + "    -->     compareTo = " + name.compareTo(name3));


        // COMPARETOIGNORECASE : Compares two strings lexicographically, ignoring case.
        System.out.println(name + "  " + name3 + "    -->     compareToIgnoreCase = " + name.compareToIgnoreCase(name3));


        // CONCAT : Concatenates (joins) two strings.
        System.out.println(name + "  " + name3 + "    -->     Concat = " + name.concat(name3));


        // CONTAINS : Checks if the string contains the specified sequence of characters.
        System.out.println(name + "    -->     contains = " + name.contains("w"));


        // STARTSWITH : Checks if the string starts with the specified prefix.
        System.out.println(name + "    -->     startsWith = " + name.startsWith("w"));


        // ENDSWITH : Checks if the string ends with the specified suffix.
        System.out.println(name + "    -->     endsWith = " + name.endsWith("e"));


        // ISEMPTY : Checks if the string is empty (length is 0).
        String name4 = "";
        System.out.println(name4 + "    -->     isEmpty = " + name4.isEmpty());


        // REPLACE : Replaces all occurrences of a character or substring with another character or substring.
        System.out.println(name + "    -->     replace = " + name.replace("l", " "));


        // REPLACEFIRST : Replaces the first occurrence of a substring with another substring.
        String name5 = "welcome to our class";
        System.out.println(name5 + "    -->     replaceFirst = " + name5.replaceFirst("welcome", "good morning"));


        // REPLACEALL : Replaces each substring that matches the given regular expression with the given replacement.
        String name6 = "welcome to to our class";
        System.out.println(name6 + "    -->     replaceAll = " + name6.replaceAll("to", " "));


        // REPEAT : Returns a string whose value is the concatenation of this string repeated a given number of times.
        System.out.println(name + "    -->     repeat = " + name.repeat(3));


        // SUBSTRING : Returns a new string that is a substring of this string.
        System.out.println(name + "    -->     substring = " + name.substring(2));

    }
}