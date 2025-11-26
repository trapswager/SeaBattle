import java.util.*;

public class SeaBattle {

    static final int SIZE = 10;
    static final char EMPTY = '.';
    static final char SHIP = 'X';
    static final char HIT = '*';
    static final char MISS = 'O';

    public static void main(String[] args) {
        char[][] playerField = new char[SIZE][SIZE];
        char[][] enemyField = new char[SIZE][SIZE];

        fillField(playerField);
        fillField(enemyField);

        placeShips(enemyField); // компьютеру ставим корабли

        Scanner sc = new Scanner(System.in);

        while (true) {
            // выводим поле (вражеские корабли не показываем)
            printHiddenField(enemyField);

            System.out.print("\nВведите координату (A5): ");
            String input = sc.nextLine().toUpperCase();

            if (input.length() < 2) {
                System.out.println("Неверный формат!");
                continue;
            }

            int row = input.charAt(0) - 'A';
            int col = Character.getNumericValue(input.charAt(1));

            if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
                System.out.println("Неверная координата!");
                continue;
            }

            // выстрел игрока
            if (enemyField[row][col] == SHIP) {
                System.out.println("Попадание!");
                enemyField[row][col] = HIT;
            } else if (enemyField[row][col] == EMPTY) {
                System.out.println("Мимо!");
                enemyField[row][col] = MISS;
            } else {
                System.out.println("Уже стреляли сюда!");
            }

            if (checkWin(enemyField)) {
                System.out.println("Ты победила!");
                break;
            }

            // ход компьютера
            Random r = new Random();
            int cr = r.nextInt(SIZE);
            int cc = r.nextInt(SIZE);

            System.out.println("Компьютер стреляет в: " + (char)(cr + 'A') + cc);

            if (playerField[cr][cc] == SHIP) {
                System.out.println("Компьютер попал!");
                playerField[cr][cc] = HIT;
            } else if (playerField[cr][cc] == EMPTY) {
                System.out.println("Компьютер промазал!");
                playerField[cr][cc] = MISS;
            }

            if (checkWin(playerField)) {
                System.out.println("Компьютер победил!");
                break;
            }
        }
    }

    static void fillField(char[][] field) {
        for (int i = 0; i < SIZE; i++)
            Arrays.fill(field[i], EMPTY);
    }

    static void placeShips(char[][] field) {
        Random r = new Random();
        for (int i = 0; i < 10; i++) {
            int row = r.nextInt(SIZE);
            int col = r.nextInt(SIZE);
            field[row][col] = SHIP;
        }
    }

    static void printHiddenField(char[][] field) {
        System.out.print("  ");
        for (int i = 0; i < SIZE; i++)
            System.out.print(i + " ");
        System.out.println();

        for (int i = 0; i < SIZE; i++) {
            System.out.print((char) ('A' + i) + " ");
            for (int j = 0; j < SIZE; j++) {
                if (field[i][j] == SHIP)
                    System.out.print(EMPTY + " ");
                else
                    System.out.print(field[i][j] + " ");
            }
            System.out.println();
        }
    }

    static boolean checkWin(char[][] field) {
        for (char[] row : field)
            for (char cell : row)
                if (cell == SHIP)
                    return false;
        return true;
    }
}

