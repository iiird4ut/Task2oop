public class Board {
    Ship[][] board = new Ship[10][10];

    boolean isFree(int x, int y){ // работает
        if(board[x][y] == null) return true;
        return false;
    }


    boolean isPossiblePosition(int x, int y){ // работает
        if(x > 9 || x < 0 || y > 9 || y < 0) return false;
        return true;
    }

    void setPositionOfDirection(int x, int y, Directions direction, Ship typeShip) { // работает
         int countCells = typeShip.getCountCell();
        switch (direction) {
            case NORTH -> {
                int count = 0;
                for (int i = 0; i < countCells; i++) {
                    if (isPossiblePosition(x, y - i) && isFree(x, y - i)) {
                        count += 1;
                    }
                }
                if (count == countCells) {
                    for (int j = 0; j < countCells; j++) {
                        board[x][y - j] = typeShip;
                        typeShip.setX(x);
                        typeShip.setY(y - j);
                    }
                } else throw new IndexOutOfBoundsException();
            }

            case SOUTH -> {
                int count = 0;
                for (int i = 0; i < countCells; i++) {
                    if (isPossiblePosition(x, y + i) && isFree(x, y + i)) {
                        count += 1;
                    }
                }
                if (count == countCells) {
                    for (int j = 0; j < countCells; j++) {
                        board[x][y + j] = typeShip;
                        typeShip.setX(x);
                        typeShip.setY(y + j);
                    }
                } else throw new IndexOutOfBoundsException();
            }

            case EAST -> {
                int count = 0;
                for (int i = 0; i < countCells; i++) {
                    if (isPossiblePosition(x + i, y) && isFree(x + i, y)) {
                        count += 1;
                    }
                }
                if (count == countCells) {
                    for (int j = 0; j < countCells; j++) {
                        board[x + j][y] = typeShip;
                        typeShip.setX(x + j);
                        typeShip.setY(y);
                    }
                } else throw new IndexOutOfBoundsException();
            }
            case WEST -> {
                int count = 0;
                for (int i = 0; i < countCells; i++) {
                    if (isPossiblePosition(x - i, y) && isFree(x - i, y)) {
                        count += 1;
                    }
                }
                if (count == countCells) {
                    for (int j = 0; j < countCells; j++) {
                        board[x - j][y] = typeShip;
                        typeShip.setX(x - j);
                        typeShip.setY(y);
                    }
                } else throw new IndexOutOfBoundsException();
            }
        }
    }

    void isDestroyed(int x, int y){

    }

    int shot(int x, int y){
        if(isPossiblePosition(x, y) && isFree(x, y) == false) {
            if(board[x][y].getIsAlive()){
                board[x][y].setDamage(x, y);
                if(board[x][y].getIsAlive() == false){
                    board[x][y].isDestroyed(); // нужно удалить корабль полностью

                    return 2; // уничтожен этим выстрелом
                }
                else return 1; // подбит этим выстрелом

            }
            else{
                return 0; // корабль уничтожен
            }
        }
        else return -1; // клетка свободна


    }
}
