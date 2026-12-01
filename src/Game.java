import java.util.Scanner;
public class Game extends Board{
    void checkValue(int x){
        if(x > -1 && x < 10) return;
        else throw new IndexOutOfBoundsException();
    }

    void playerChoiceOfPosition(int countPlayer, int countShips){
        Scanner scan = new Scanner(System.in);
        System.out.println("Ход игрока " + countPlayer%3 + " : ");
        System.out.println("Введите координату по х(доступное значение находится в интервале [0,9]):");
        int xPlayer = scan.nextInt();
        checkValue(xPlayer);
        System.out.println("Введите координату по у(доступное значение находится в интервале [0,9]):");
        int yPlayer = scan.nextInt();
        checkValue(yPlayer);
        scan.nextLine();
        System.out.println("Введите направление используя слова: NORTH, SOUTH, EAST, WEST\nДопустимо ввод в любом регистре:");
        Directions directionPlayer = Directions.valueOf(scan.nextLine().toUpperCase());
        scan.nextLine();
        TypeShip typeShipPlayer = TypeShip.valueOf(scan.nextLine().toUpperCase());
        switch (typeShipPlayer){
            case BATTLESHIP ->{
                Battleship battleship = new Battleship(4);
                setPositionOfDirection(xPlayer, yPlayer, directionPlayer, battleship);
            }
            case BOAT ->{
                Boat boat = new Boat(1);
                setPositionOfDirection(xPlayer, yPlayer, directionPlayer, boat);
            }
            case CRUISER ->{
                Cruiser cruiser = new Cruiser(3);
                setPositionOfDirection(xPlayer, yPlayer, directionPlayer, cruiser);
            }
            case DESTROYER -> {
                Destroyer destroyer = new Destroyer(2);
                setPositionOfDirection(xPlayer, yPlayer, directionPlayer, destroyer);
            }
            default -> throw new RuntimeException();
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
            playerChoiceOfPosition(countPlayer, countShips);
            countShips--;
        }

    }
}
