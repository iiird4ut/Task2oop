import java.util.Scanner;
public class Game extends Board{
    Player player1 = new Player();
    Player player2 = new Player();

    void checkValue(int x){
        if(x > -1 && x < 10) return;
        else throw new IndexOutOfBoundsException();
    }

    void playerChoiceOfPosition(int countPlayer) {
            Scanner scan = new Scanner(System.in);
            System.out.println("Ход игрока " + countPlayer % 3 + " : ");
            System.out.println("Введите координату по х(доступное значение находится в интервале [0,9]):");
            int xPlayer = scan.nextInt();
            checkValue(xPlayer);
            System.out.println("Введите координату по у(доступное значение находится в интервале [0,9]):");
            int yPlayer = scan.nextInt();
            checkValue(yPlayer);
            scan.nextLine();
            System.out.println("Введите направление используя слова: NORTH, SOUTH, EAST, WEST\nДопустимо ввод в любом регистре:");
            Directions directionPlayer = Directions.valueOf(scan.nextLine().toUpperCase());
            TypeShip typeShipPlayer = TypeShip.valueOf(scan.nextLine().toUpperCase());
            if(countPlayer % 3 == 1) {
                switch (typeShipPlayer) {
                    case BATTLESHIP -> {
                        if (player1.countBattleship > 0) {
                            Battleship battleship = new Battleship(4);
                            setPositionOfDirection(xPlayer, yPlayer, directionPlayer, battleship);
                            player1.minusCountBattleship();
                        }
                    }
                    case BOAT -> {
                        if (player1.countBoat > 0) {
                            Boat boat = new Boat(1);
                            setPositionOfDirection(xPlayer, yPlayer, directionPlayer, boat);
                            player1.minusCountBoat();
                        }
                    }
                    case CRUISER -> {
                        if (player1.countCruiser > 0) {
                            Cruiser cruiser = new Cruiser(3);
                            setPositionOfDirection(xPlayer, yPlayer, directionPlayer, cruiser);
                            player1.minusCountCruiser();
                        }
                    }
                    case DESTROYER -> {
                        if (player1.countDestroyer > 0) {
                            Destroyer destroyer = new Destroyer(2);
                            setPositionOfDirection(xPlayer, yPlayer, directionPlayer, destroyer);
                            player1.minusCountDestroyer();
                        }
                    }
                    default -> throw new RuntimeException();
                }
            }
            if(countPlayer % 3 == 2){
                switch (typeShipPlayer) {
                    case BATTLESHIP -> {
                        if (player2.countBattleship > 0) {
                            Battleship battleship = new Battleship(4);
                            setPositionOfDirection(xPlayer, yPlayer, directionPlayer, battleship);
                            player2.minusCountBattleship();
                        }
                    }
                    case BOAT -> {
                        if (player2.countBoat > 0) {
                            Boat boat = new Boat(1);
                            setPositionOfDirection(xPlayer, yPlayer, directionPlayer, boat);
                            player2.minusCountBoat();
                        }
                    }
                    case CRUISER -> {
                        if (player2.countCruiser > 0) {
                            Cruiser cruiser = new Cruiser(3);
                            setPositionOfDirection(xPlayer, yPlayer, directionPlayer, cruiser);
                            player2.minusCountCruiser();
                        }
                    }
                    case DESTROYER -> {
                        if (player2.countDestroyer > 0) {
                            Destroyer destroyer = new Destroyer(2);
                            setPositionOfDirection(xPlayer, yPlayer, directionPlayer, destroyer);
                            player2.minusCountDestroyer();
                        }
                    }
                    default -> throw new RuntimeException();
                }
            }
    }

    public void startGame(){
        int countPlayer = 1;
        int countShips = 7;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Игра запущена \nДобро пожаловать \nРасставьте корабли по позициям, вам доступно: ");
        System.out.println("1 линкор(4 клетки)\n2 крейсера(3 клетки) \n3 эсминца(2 клетки)\n1 катер(1 клетка)");
        System.out.println("Введите положения кораблей в формате:\n1)Стартовая точка\n2)Направление, в которое будет ставиться остальные точки\n3)Тип корабля ");

        for(int i = 0; i < countShips; i++) {
            playerChoiceOfPosition(countPlayer);
            countShips--;
        }
        countPlayer++;

    }
}
