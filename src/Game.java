
import java.util.Scanner;

public class Game extends Board {

    private final Player player1 = new Player();
    private final Player player2 = new Player();
    private final Scanner scanner = new Scanner(System.in);

    void checkValue(int value) {
        if (value < 0 || value > 9) {
            throw new IndexOutOfBoundsException(
                    "Координата должна находиться в диапазоне [0, 9]"
            );
        }
    }

    private int readInt(String message) {
        while (true) {
            System.out.println(message);

            try {
                int value = Integer.parseInt(scanner.next());

                if (value >= 0 && value <= 9) {
                    return value;
                }

                System.out.println("Введите число от 0 до 9.");

            } catch (NumberFormatException e) {
                System.out.println("Необходимо ввести целое число.");
            }
        }
    }

    private Directions readDirection() {
        while (true) {
            System.out.println(
                    "Введите направление: NORTH, SOUTH, EAST, WEST"
            );

            try {
                return Directions.valueOf(
                        scanner.next().toUpperCase()
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Неизвестное направление.");
            }
        }
    }

    private TypeShip readTypeShip() {
        while (true) {
            System.out.println(
                    "Введите тип корабля: BATTLESHIP, CRUISER, DESTROYER, BOAT"
            );

            try {
                return TypeShip.valueOf(
                        scanner.next().toUpperCase()
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Неизвестный тип корабля.");
            }
        }
    }

    void playerChoiceOfPosition(boolean flagPlayer) {

        Player currentPlayer = flagPlayer ? player1 : player2;

        System.out.println(
                "\nХод расстановки игрока " + (flagPlayer ? 1 : 2)
        );

        int x = readInt("Введите координату X:");
        int y = readInt("Введите координату Y:");

        Directions direction = readDirection();
        TypeShip typeShip = readTypeShip();

        Ship newShip = null;

        switch (typeShip) {
            case BATTLESHIP -> {
                if (currentPlayer.getCountBattleship() > 0) {
                    newShip = new Battleship(4);
                }
            }
            case CRUISER -> {
                if (currentPlayer.getCountCruiser() > 0) {
                    newShip = new Cruiser(3);
                }
            }
            case DESTROYER -> {
                if (currentPlayer.getCountDestroyer() > 0) {
                    newShip = new Destroyer(2);
                }
            }
            case BOAT -> {
                if (currentPlayer.getCountBoat() > 0) {
                    newShip = new Boat(1);
                }
            }
        }

        if (newShip == null) {
            System.out.println(
                    "Вы уже разместили все корабли данного типа."
            );
            return;
        }

        boolean result = setPositionOfDirection(
                x, y, direction, newShip
        );

        if (!result) {
            System.out.println(
                    "Невозможно разместить корабль в данной позиции."
            );
            return;
        }

        currentPlayer.addIdPlayer(newShip.getId());

        switch (typeShip) {
            case BATTLESHIP -> currentPlayer.minusCountBattleship();
            case CRUISER -> currentPlayer.minusCountCruiser();
            case DESTROYER -> currentPlayer.minusCountDestroyer();
            case BOAT -> currentPlayer.minusCountBoat();
        }

        System.out.println("Корабль успешно размещён.");
    }

    private void placementShips(Player player, boolean flagPlayer) {
        while (player.getCountShipToPlace() > 0) {
            playerChoiceOfPosition(flagPlayer);
        }

        System.out.println(
                "\nИгрок " + (flagPlayer ? 1 : 2) +
                        " завершил расстановку кораблей."
        );
    }

    boolean middleGame(boolean flagPlayer) {

        Player currentPlayer = flagPlayer ? player1 : player2;

        int playerNumber = flagPlayer ? 1 : 2;

        System.out.println("\nХод игрока " + playerNumber);

        int x = readInt("Введите координату X:");
        int y = readInt("Введите координату Y:");

        if (currentPlayer.resultShotPlayer[x][y] != '-') {
            System.out.println("Вы уже стреляли в эту клетку.");
            return flagPlayer;
        }

        Ship targetShip = board[x][y];

        if (targetShip != null &&
                currentPlayer.checkId(targetShip.getId())) {
            System.out.println(
                    "Нельзя стрелять по собственному кораблю."
            );
            return flagPlayer;
        }

        int statusShot = shot(x, y);

        switch (statusShot) {
            case -1 -> {
                System.out.println("Клетка недоступна.");
                return flagPlayer;
            }

            case 0 -> {
                currentPlayer.resultShotPlayer[x][y] = '*';
                System.out.println("Мимо!");
            }

            case 1 -> {
                currentPlayer.resultShotPlayer[x][y] = '@';
                System.out.println("Попадание!");
            }

            case 2 -> {
                String shipId = targetShip.getId();

                for (int i = 0; i < 10; i++) {
                    for (int j = 0; j < 10; j++) {
                        Ship ship = board[i][j];

                        if (ship != null &&
                                shipId.equals(ship.getId())) {
                            currentPlayer.resultShotPlayer[i][j] = '#';
                        }
                    }
                }

                currentPlayer.plusCountDestroyedShip();
                currentPlayer.minusCountShip();

                System.out.println("Корабль уничтожен!");
            }

            default -> {
                System.out.println("Неизвестный результат выстрела.");
                return flagPlayer;
            }
        }

        currentPlayer.printResultShotPlayer();

        return !flagPlayer;
    }

    private void checkWinner() {

        if (player1.getCountShip() == 0) {
            System.out.println("\nПОБЕДИЛ ИГРОК 1!");
        } else if (player2.getCountShip() == 0) {
            System.out.println("\nПОБЕДИЛ ИГРОК 2!");
        }

        System.out.println(
                "Уничтожено кораблей игроком 1: " +
                        player1.getCountDestroyedShip()
        );

        System.out.println(
                "Уничтожено кораблей игроком 2: " +
                        player2.getCountDestroyedShip()
        );
    }

    public void startGame() {

        System.out.println("ИГРА МОРСКОЙ БОЙ\n");

        System.out.println(
                "Каждому игроку доступно:\n" +
                        "1 линкор (4 клетки)\n" +
                        "2 крейсера (3 клетки)\n" +
                        "3 эсминца (2 клетки)\n" +
                        "1 катер (1 клетка)\n"
        );

        placementShips(player1, true);
        placementShips(player2, false);

        System.out.println(
                "\nВсе корабли расставлены.\nНачинается игра!"
        );

        boolean flagPlayer = true;

        while (player1.getCountShip() > 0 &&
                player2.getCountShip() > 0) {
            flagPlayer = middleGame(flagPlayer);
        }

        checkWinner();
        scanner.close();
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.startGame();
    }
}
