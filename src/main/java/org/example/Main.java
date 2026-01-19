package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    }

    static String translate(String text) {

        if (text == null || text.isEmpty()) {
            return text;
        }

        StringBuilder result = new StringBuilder();
        StringBuilder word = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetter(c)) {
                word.append(c);
            } else {

                if (word.length() > 0) {
                    String w = word.toString();
                    boolean isCapitalized = Character.isUpperCase(w.charAt(0));
                    String lower = w.toLowerCase();

                    int firstConsonantIndex = -1;

                    for (int j = 0; j < lower.length(); j++) {
                        char ch = lower.charAt(j);
                        boolean isVowel =
                                ch == 'a' || ch == 'e' || ch == 'i'
                                        || ch == 'o' || ch == 'u' || ch == 'y';

                        if (!isVowel) {
                            firstConsonantIndex = j;
                            break;
                        }
                    }

                    String translated;

                    if (firstConsonantIndex == -1) {
                        translated = lower + "yay";
                    } else {
                        translated = lower.substring(firstConsonantIndex + 1)
                                + lower.charAt(firstConsonantIndex) + "ay";
                    }

                    if (isCapitalized) {
                        translated = Character.toUpperCase(translated.charAt(0))
                                + translated.substring(1);
                    }

                    result.append(translated);
                    word.setLength(0);
                }

                result.append(c);
            }
        }

        if (word.length() > 0) {
            String w = word.toString();
            boolean isCapitalized = Character.isUpperCase(w.charAt(0));
            String lower = w.toLowerCase();

            int firstConsonantIndex = -1;

            for (int j = 0; j < lower.length(); j++) {
                char ch = lower.charAt(j);
                boolean isVowel =
                        ch == 'a' || ch == 'e' || ch == 'i'
                                || ch == 'o' || ch == 'u' || ch == 'y';

                if (!isVowel) {
                    firstConsonantIndex = j;
                    break;
                }
            }

            String translated;

            if (firstConsonantIndex == -1) {
                translated = lower + "yay";
            } else {
                translated = lower.substring(firstConsonantIndex + 1)
                        + lower.charAt(firstConsonantIndex) + "ay";
            }

            if (isCapitalized) {
                translated = Character.toUpperCase(translated.charAt(0))
                        + translated.substring(1);
            }

            result.append(translated);
        }

        return result.toString();
    }

}