package org.example;

import java.util.*;

public class Game {
    private static final int MAX_ATTEMPTS = 8;
    private GameState state;
    private final String secretWord;
    private int attemptsLeft;
    private final Board board;


    public Game() {
        this(new Word().getSecretWord());
    }

    public Game(String secretWord) {
        this.secretWord = secretWord;
        this.board = new Board(secretWord.length());
        this.state = GameState.INPROGRESS;
        this.attemptsLeft = MAX_ATTEMPTS;
    }

    private boolean isCorrectLetter(char chooseLetter) {
        return secretWord.contains(String.valueOf(chooseLetter));
    }

    public void makeMove() {
        while (checkWinner() == GameState.INPROGRESS) {
            board.render(attemptsLeft);
            char letter = board.userInput();
            if (isCorrectLetter(letter)) {
                List<Integer> positionsForOpen = findPositionLetter(letter, secretWord);
                board.openLetterInLine(positionsForOpen, letter);
                continue;
            }
            attemptsLeft--;
        }
        board.render(attemptsLeft);
    }

    private GameState checkWinner() {
        if (board.getMask().toLowerCase().equals(secretWord) && attemptsLeft > 0) {
            state = GameState.WIN;
        } else if (attemptsLeft == 0) {
            state = GameState.LOSE;
        }
        return state;
        //System.exit(0);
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
}
