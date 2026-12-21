package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String welcomeMessage = "Начать игру? (Да/Нет)";
        System.out.println(welcomeMessage);
        while (true) {
            String input = scanner.next().trim();
            if (!input.equals("Да")) {
                break;
            }
            Game game = new Game();
            game.makeMove();
            System.out.println("Заново? (Да/Нет)");
        }
    }
}
