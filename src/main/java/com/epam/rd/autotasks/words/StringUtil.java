package com.epam.rd.autotasks.words;

import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Arrays;
import java.util.StringJoiner;

public class StringUtil {
    public static int countEqualIgnoreCaseAndSpaces(String[] words, String sample) {
        int num_words = 0;

        if (words == null || sample == null || sample.equals("") || words.length == 0) {
            return 0;
        } else {
            sample = sample.trim();
            for (String string : words) {
                if (string != null && !string.equals("") && string.trim().equalsIgnoreCase(sample)) {
                    num_words++;
                }
            }
            return num_words;
        }
    }

    public static String[] splitWords(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        } else {
            Pattern p = Pattern.compile("[,.;: ?!]");
            String[] string = p.split(text);
            if (string == null || string.length == 0) {
                return null;
            } else {
                int cont = 0;
                for (String string2 : string) {
                    if (string2 != null && !string2.isBlank()) {
                        cont++;
                    }
                }
                String[] new_string_array = new String[cont];
                int i = 0;
                for (String string2 : string) {
                    if (string2 != null && !string2.isBlank()) {
                        new_string_array[i] = string2;
                        i++;
                    }
                }
                return new_string_array;
            }
        }
    }

    public static String convertPath(String path, boolean toWin) {

        if (path == null || path.isEmpty()) {
            return null;
        }

        if (path.equals(".") || path.equals("..")) {
            return path;
        }

        if (path.contains("/\\") || path.contains("\\/"))
            return null;
        if (path.chars().filter(ch -> ch == '~').count() > 1)
            return null;
        if (path.chars().filter(ch -> ch == ':').count() > 1)
            return null;
        if (path.contains("~") && path.contains("\\"))
            return null;
        if (path.contains("C:") && path.contains("/"))
            return null;
        if (path.matches(".*C:.*C:.*"))
            return null;
        if (!path.startsWith("~") && path.contains("/~"))
            return null;

        boolean isWindows = Pattern.compile("^[A-Za-z]:|\\\\").matcher(path).find();
        boolean isUnix = Pattern.compile("^~|^/|/").matcher(path).find();

        if (toWin && isWindows)
            return path;
        if (!toWin && isUnix)
            return path;

        if (toWin && !isWindows) {
            String converted = path;

            if (converted.equals("~"))
                return "C:\\User";
            if (converted.equals("~/"))
                return "C:\\User\\";
            if (converted.startsWith("~/")) {
                converted = "C:\\User" + converted.substring(1).replace("/", "\\");
            } else if (converted.startsWith("/")) {
                converted = "C:\\" + converted.substring(1).replace("/", "\\");
            } else {
                converted = converted.replace("/", "\\");
            }

            return converted;
        }

        if (!toWin && isWindows) {
            String converted = path;

            if (converted.equals("C:\\User"))
                return "~";
            if (converted.equals("C:\\User\\"))
                return "~/";
            if (converted.startsWith("C:\\User\\")) {
                converted = "~" + converted.substring(7).replace("\\", "/");
            } else if (converted.startsWith("C:\\")) {
                converted = "/" + converted.substring(3).replace("\\", "/");
            } else {
                converted = converted.replace("\\", "/");
            }

            return converted;
        }

        return null;
    }

    public static String joinWords(String[] words) {
        if (words == null || words.length == 0) {
            return null;
        } else {
            StringJoiner sj = new StringJoiner(", ", "[", "]");
            for (String string : words) {
                if (string == null || string.equals("")) {
                    return null;
                } else {
                    sj.add(string);
                }
            }

            return sj.toString();
        }

    }

    public static void main(String[] args) {
        System.out.println("Test 1: countEqualIgnoreCaseAndSpaces");
        String[] words = new String[] { " WordS    \t", "words", "w0rds", "WOR  DS", };
        String sample = "words   ";
        int countResult = countEqualIgnoreCaseAndSpaces(words, sample);
        System.out.println("Result: " + countResult);
        int expectedCount = 2;
        System.out.println("Must be: " + expectedCount);

        System.out.println("Test 2: splitWords");
        String text = "   ,, first, second!!!! third";
        String[] splitResult = splitWords(text);
        System.out.println("Result : " + Arrays.toString(splitResult));
        String[] expectedSplit = new String[] { "first", "second", "third" };
        System.out.println("Must be: " + Arrays.toString(expectedSplit));

        System.out.println("Test 3: convertPath");
        String unixPath = "/dev/~/";
        String convertResult = convertPath(unixPath, true);
        System.out.println("Result: " + convertResult);
        String expectedWinPath = "C:\\some\\unix\\path";
        System.out.println("Must be: " + expectedWinPath);

        System.out.println("Test 4: joinWords");
        String[] toJoin = new String[] { "go", "with", "the", "", "FLOW" };
        String joinResult = joinWords(toJoin);
        System.out.println("Result: " + joinResult);
        String expectedJoin = "[go, with, the, FLOW]";
        System.out.println("Must be: " + expectedJoin);
    }
}