package org.example;

import java.util.*;

// Весь текст и графику перенести в Board. Тут оставить только игровую логику
public class Game {
    private static final int MAX_ATTEMPTS = 6;
    private GameStatus status;
    private final String secretWord;
    private int attemptsLeft;
    private Board board;


    public Game() {
        Word word = new Word();
        this(word.getSecretWord());
    }

    public Game(String secretWord) {
        this.secretWord = secretWord.toLowerCase();
        this.board = new Board(this.secretWord.length());
        this.status = GameStatus.INPROGRESS;
        this.attemptsLeft = MAX_ATTEMPTS;
    }

    public GameStatus makeMove() {
        System.out.println(this.board.mask);
        char letter = this.board.userInput();
        System.out.println(this.board.usedLetterSet);
        if (this.secretWord.contains(String.valueOf(letter))) {
            List<Integer> positionsForOpen = this.board.findPositionLetter(letter, this.secretWord);
            this.board.openLetterInLine(positionsForOpen, letter);
            return GameStatus.CORRECT;
        }
        attemptsLeft--;
        return GameStatus.WRONG;
    }

    public boolean isGameOver() {
        return this.board.mask.toString().toLowerCase().equals(this.secretWord) || this.attemptsLeft == 0;
    }

    private void checkWinner() {
        if (this.attemptsLeft > 0) {
            this.status = GameStatus.WIN;
            System.out.println(this.secretWord);
            System.out.println("WIN");
            System.exit(0);
        } else {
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


}
