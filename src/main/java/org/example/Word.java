package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

// Мб в будущем стоит добавить частоту появления слов и выдавать самые редкие слова
public class Word {
    private static Integer minLength = 4;
    private static List<String> secretWords = new ArrayList<>();

    // Конструктор под сложность слов => сложность игры
//    public Word(GameLevel level) {
//        if level = ... {
//            minLength = ...
//        }
//        ...
//          Word();
//    }

    public Word() {
        String secretWordsFilePath = "src/main/resources/words.txt";
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(secretWordsFilePath)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.trim().split("\\s+");
                for (String part : parts) {
                    if (!part.isEmpty()) {
                        if (validateWord(part)) {
                            secretWords.add(part);
                            System.out.println(part);
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<String> getSecretWords() {
        return secretWords;
    }

    public static void setSecretWords(List<String> secretWords) {
        Word.secretWords = secretWords;
    }

    public static boolean validateWord(String word) {
        if (word != null) {
            boolean hasMinimumLength = word.length() >= minLength;
            boolean containsOnlyLetter = word.matches("[a-zA-Z]+") || word.matches("[а-яА-ЯЁё]+");
            return hasMinimumLength && containsOnlyLetter;
        }
        return false;
    }

    public String getSecretWord() {
        List<String> words = getSecretWords();
        int index = (int) (Math.random() * words.size());
        return words.get(index);
    }
}
