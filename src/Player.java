
import java.util.UUID;

class Player {

    final String id;

    private int countShip = 7;

    private int countBoat = 1;
    private int countBattleship = 1;
    private int countCruiser = 2;
    private int countDestroyer = 3;

    private int countDestroyedShip = 0;

    private final String[] shipsId = new String[7];

    final char[][] resultShotPlayer = new char[10][10];

    Player() {

        this.id = UUID.randomUUID().toString();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                resultShotPlayer[i][j] = '-';
            }
        }
    }

    int getCountShip() {
        return countShip;
    }

    int getCountShipToPlace() {
        return countBoat + countBattleship +
                countCruiser + countDestroyer;
    }

    int getCountBoat() {
        return countBoat;
    }

    int getCountBattleship() {
        return countBattleship;
    }

    int getCountCruiser() {
        return countCruiser;
    }

    int getCountDestroyer() {
        return countDestroyer;
    }

    int getCountDestroyedShip() {
        return countDestroyedShip;
    }

    void minusCountShip() {
        if (countShip > 0) {
            countShip--;
        }
    }

    void minusCountBoat() {
        if (countBoat > 0) countBoat--;
    }

    void minusCountBattleship() {
        if (countBattleship > 0) countBattleship--;
    }

    void minusCountCruiser() {
        if (countCruiser > 0) countCruiser--;
    }

    void minusCountDestroyer() {
        if (countDestroyer > 0) countDestroyer--;
    }

    void plusCountDestroyedShip() {
        countDestroyedShip++;
    }

    void addIdPlayer(String id) {

        for (int i = 0; i < shipsId.length; i++) {
            if (shipsId[i] == null) {
                shipsId[i] = id;
                return;
            }
        }

        throw new IllegalStateException(
                "Массив идентификаторов кораблей заполнен."
        );
    }

    boolean checkId(String id) {

        if (id == null) {
            return false;
        }

        for (String shipId : shipsId) {
            if (id.equals(shipId)) {
                return true;
            }
        }

        return false;
    }

    void printResultShotPlayer() {

        System.out.println("\n   0 1 2 3 4 5 6 7 8 9");

        for (int i = 0; i < 10; i++) {

            System.out.print(i + "  ");

            for (int j = 0; j < 10; j++) {
                System.out.print(resultShotPlayer[i][j] + " ");
            }

            System.out.println();
        }
    }
}
