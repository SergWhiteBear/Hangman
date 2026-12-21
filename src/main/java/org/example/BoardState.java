package org.example;

public enum BoardState {
    EMPTY(
            "  +---+\n" +
                    "  |   |\n" +
                    "  |   |\n" +
                    "  |\n" +
                    "  |\n" +
                    "  |\n" +
                    "  |\n" +
                    "=========\n"
    ),
    CHAIR(
            "  +---+\n" +
                    "  |   |\n" +
                    "  |   |\n" +
                    "  |\n" +
                    "  |\n" +
                    "  |\n" +
                    "  |  TT\n" +
                    "=========\n"
    ),
    HEAD(
            "  +---+\n" +
                    "  |   |\n" +
                    "  |   |\n" +
                    "  |   O\n" +
                    "  |\n" +
                    "  |\n" +
                    "  |  TT\n" +
                    "=========\n"
    ),
    BODY(
            "  +---+\n" +
                    "  |   |\n" +
                    "  |   |\n" +
                    "  |   O\n" +
                    "  |   |\n" +
                    "  |\n" +
                    "  |  TT\n" +
                    "=========\n"
    ),
    LEFT_HAND(
            "  +---+\n" +
                    "  |   |\n" +
                    "  |   |\n" +
                    "  |   O\n" +
                    "  |  /|\n" +
                    "  |\n" +
                    "  |  TT\n" +
                    "=========\n"
    ),
    RIGHT_HAND(
            "  +---+\n" +
                    "  |   |\n" +
                    "  |   |\n" +
                    "  |   O\n" +
                    "  |  /|\\\n" +
                    "  |\n" +
                    "  |  TT\n" +
                    "=========\n"
    ),
    LEFT_LEG(
            "  +---+\n" +
                    "  |   |\n" +
                    "  |   |\n" +
                    "  |   O\n" +
                    "  |  /|\\\n" +
                    "  |  /\n" +
                    "  |  TT\n" +
                    "=========\n"
    ),
    RIGHT_LEG(
            "  +---+\n" +
                    "  |   |\n" +
                    "  |   |\n" +
                    "  |   O\n" +
                    "  |  /|\\\n" +
                    "  |  / \\\n" +
                    "  |  TT\n" +
                    "=========\n"
    ),
    DELETE_CHAIR(
            "  +---+\n" +
                    "  |   |\n" +
                    "  |   |\n" +
                    "  |   O\n" +
                    "  |  /|\\\n" +
                    "  |  / \\\n" +
                    "  |\n" +
                    "=========\n"
    );


    private final String consoleOutput;

    BoardState(String consoleOutput) {
        this.consoleOutput = consoleOutput;
    }

    @Override
    public String toString() {
        return consoleOutput;
    }
}
