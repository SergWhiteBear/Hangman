package org.example;

import java.util.*;


public class Board {
    private static final char symbolForFill = '_';
    private final Set<Character> usedLetterSet;
    private StringBuilder mask;

    private static final BoardState[] BOARDSTATES_TO_ATTEMPTS = {
            BoardState.DELETE_CHAIR,// 8
            BoardState.RIGHT_LEG,// 7
            BoardState.LEFT_LEG,// 6
            BoardState.RIGHT_HAND,// 5
            BoardState.LEFT_HAND,// 4
            BoardState.BODY,// 3
            BoardState.HEAD,// 2
            BoardState.CHAIR,// 1
            BoardState.EMPTY// 0
    };

    public Board(int lengthMask) {
        this.usedLetterSet = new HashSet<>();
        this.mask = new StringBuilder(String.valueOf(symbolForFill).repeat(lengthMask));
    }

    private boolean isValidInput(String input) {
        return input.length() == 1 && Character.isLetter(input.charAt(0));
    }

    public Character userInput() {
        String input;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("Введите букву: ");
            input = scanner.nextLine().trim();
            if (!isValidInput(input)) {
                System.out.println("Некорректный ввод: нужна ровно одна буква.");
                continue;
            }
            char letter = Character.toLowerCase(input.charAt(0));
            if (usedLetterSet.contains(letter)) {
                System.out.println("Эта буква уже была, попробуйте другую.");
                continue;
            }
            usedLetterSet.add(letter);
            return letter;
        } while (true);
    }

    public void openLetterInLine(List<Integer> positions, Character letter) {
        for (int pos : positions) {
            if (pos == 0) {
                mask.setCharAt(pos, Character.toUpperCase(letter));
                continue;
            }
            mask.setCharAt(pos, letter);
        }
    }

    public String getMask() {
        return mask.toString();
    }

    private boolean maskIsFullyFilled() {
        return mask.indexOf(String.valueOf(symbolForFill)) == -1;
    }

    public void render(int attemptsLeft) {
        System.out.println(BOARDSTATES_TO_ATTEMPTS[attemptsLeft]);
        System.out.println(mask);
        System.out.println(usedLetterSet);
        if (maskIsFullyFilled() && attemptsLeft > 0) {
            System.out.println("Победа победа победа!!!");
        } else if (attemptsLeft == 0) {
            System.out.println("Проиграл, попробуй снова.");
        }
    }

}
