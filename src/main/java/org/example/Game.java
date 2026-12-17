package org.example;

import java.util.*;

// Весь текст и графику перенести в Board. Тут оставить только игровую логику
public class Game {
    private static final int MAX_ATTEMPTS = 6;
    private GameStatus status;
    private final String secretWord;
    private int attemptsLeft;
    Scanner scanner = new Scanner(System.in);
    private final Set<Character> usedLetterSet;
    StringBuilder mask;

    public Game() {
        Word word = new Word();
        this(word.getSecretWord());
    }

    public Game(String secretWord) {
        this.secretWord = secretWord.toLowerCase();
        this.status = GameStatus.INPROGRESS;
        this.attemptsLeft = MAX_ATTEMPTS;
        this.usedLetterSet = new HashSet<>();
        this.mask = new StringBuilder("_".repeat(this.secretWord.length()));
    }

    public GameStatus makeMove() {
        System.out.println(this.mask);
        char letter = userInput();
        System.out.println(this.usedLetterSet);
        if (this.secretWord.contains(String.valueOf(letter))) {
            List<Integer> positionsForOpen = findPositionLetter(letter, this.secretWord);
            openLetterInLine(positionsForOpen, letter);
            return GameStatus.CORRECT;
        }
        attemptsLeft--;
        return GameStatus.WRONG;
    }

    public boolean isGameOver() {
        return this.mask.toString().toLowerCase().equals(this.secretWord) || this.attemptsLeft == 0;
    }

    private void checkWinner() {
        if (this.attemptsLeft > 0) {
            this.status = GameStatus.WIN;
            System.out.println("WIN");
            System.exit(0);
        }
        else {
            this.status = GameStatus.LOSE;
            System.out.println("LOSE");
            System.exit(0);
        }

    }

    public void guessWord() {
        while (!isGameOver()) {
            this.status = makeMove();

            if (this.status == GameStatus.CORRECT) {
                System.out.println("GOOD:>");
                //Отрисовка корректного случая
            } else if (this.status == GameStatus.WRONG) {
                System.out.println("BAD:>");
                //Отрисовка ошибочного случая
            }

        }
        checkWinner();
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

    private List<Integer> findPositionLetter(Character letter, String word) {
        List<Integer> idxLetter = new ArrayList<>();
        int idx = word.indexOf(letter);
        while (idx != -1) {
            idxLetter.add(idx);
            idx = word.indexOf(letter, idx + 1);
        }
        return idxLetter;
    }

    private void openLetterInLine(List<Integer> positions, Character letter) {
        for (int pos : positions) {
            if (pos == 0) {
                this.mask.setCharAt(pos, Character.toUpperCase(letter));
                continue;
            }
            this.mask.setCharAt(pos, letter);
        }
    }

}
