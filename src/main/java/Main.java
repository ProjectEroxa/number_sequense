import java.util.Scanner;

/*
Задание
Напишите программу, которая выводит n первых элементов
последовательности 122333444455555… (число повторяется столько
раз, чему оно равно).
 */

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.print("Введите все элементы последовательности (1234567890): ");
            String sequence = scanner.nextLine();
            // Проверка на пустоту строки
            if (sequence.isEmpty()) {
                System.out.println("Ошибка! Вы ничего не ввели");
                continue;
            }
            // Проверка на наличие иных знаков, отличных от 1234567890
            if (!sequence.matches("\\d+")) {
                System.out.println("Ваша строка содержит символы не из последовательности!");
                continue;
            }
            // Основная логика
            int sumZero = 0;
            int sumOne = 0;
            int sumTwo = 0;
            int sumThree = 0;
            int sumFour = 0;
            int sumFive = 0;
            int sumSix = 0;
            int sumSeven = 0;
            int sumEight = 0;
            int sumNine = 0;

            for (int i = 0; i < sequence.length(); i++) {
                char c = sequence.charAt(i);
                switch (c) {
                    case '0' -> sumZero++;
                    case '1' -> sumOne++;
                    case '2' -> sumTwo++;
                    case '3' -> sumThree++;
                    case '4' -> sumFour++;
                    case '5' -> sumFive++;
                    case '6' -> sumSix++;
                    case '7' -> sumSeven++;
                    case '8' -> sumEight++;
                    case '9' -> sumNine++;
                    case ' ' -> {}  // Пропускаем пробелы
                }
            }
            System.out.println("Цифра 0 повторяется: " + sumZero + " раз" +
                    "\nЦифра 1 повторяется: " + sumOne + " раз" +
                    "\nЦифра 2 повторяется: " + sumTwo + " раз" +
                    "\nЦифра 3 повторяется: " + sumThree + " раз" +
                    "\nЦифра 4 повторяется: " + sumFour + " раз" +
                    "\nЦифра 5 повторяется: " + sumFive + " раз" +
                    "\nЦифра 6 повторяется: " + sumSix + " раз" +
                    "\nЦифра 7 повторяется: " + sumSeven + " раз" +
                    "\nЦифра 8 повторяется: " + sumEight + " раз" +
                    "\nЦифра 9 повторяется: " + sumNine + " раз");

            // Запрос на выход
            System.out.println();
            System.out.println("Для завершения введите ВЫХОД, для продолжения нажмите Enter:");
            String userInput = scanner.nextLine().trim();

            if (userInput.equalsIgnoreCase("ВЫХОД")) {
                System.out.println("До свидания!");
                running = false;  // Завершаем цикл
            }
        }
        scanner.close();
    }
}