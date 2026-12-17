package org.example;

import java.util.*;

// Добавить метод render, Закончить отрисовку, написать тесты
public class Board {
    public Scanner scanner = new Scanner(System.in);
    public final Set<Character> usedLetterSet;
    public StringBuilder mask;

    public Board(int lengthMask) {
        this.usedLetterSet = new HashSet<>();
        this.mask = new StringBuilder("_".repeat(lengthMask));
    }

    private boolean isValidInput(String input) {
        return input.length() == 1 && Character.isLetter(input.charAt(0));
    }

    public Character userInput() {
        String input;
        do {
            System.out.print("Введите букву: ");
            input = scanner.nextLine().trim();
            if (!isValidInput(input)) {
                System.out.println("Некорректный ввод: нужна ровно одна буква.");
                continue;
            }
            char letter = Character.toLowerCase(input.charAt(0));
            if (this.usedLetterSet.contains(letter)) {
                System.out.println("Эта буква уже была, попробуйте другую.");
                continue;
            }
            this.usedLetterSet.add(letter);
            return letter;
        } while (true);
    }

    public List<Integer> findPositionLetter(Character letter, String word) {
        List<Integer> idxLetter = new ArrayList<>();
        int idx = word.indexOf(letter);
        while (idx != -1) {
            idxLetter.add(idx);
            idx = word.indexOf(letter, idx + 1);
        }
        return idxLetter;
    }

    public void openLetterInLine(List<Integer> positions, Character letter) {
        for (int pos : positions) {
            if (pos == 0) {
                this.mask.setCharAt(pos, Character.toUpperCase(letter));
                continue;
            }
            this.mask.setCharAt(pos, letter);
        }
    }
}
