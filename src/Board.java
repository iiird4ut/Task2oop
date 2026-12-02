public class Board {
    Ship[][] board = new Ship[10][10];
    /*
    { {[] [] [] [] [] [] [] [] [] []}
      {[] [] [] [] [] [] [] [] [] []}
      {[] [] [] [] [] [] [] [] [] []}
      {[] [] [] [] [] [] [] [] [] []}
      {[] [] [] [] [] [] [] [] [] []}
      {[] [] [] [] [] [] [] [] [] []}
      {[] [] [] [] [] [] [] [] [] []}
      {[] [] [] [] [] [] [] [] [] []}
      {[] [] [] [] [] [] [] [] [] []}
      {[] [] [] [] [] [] [] [] [] []} }
     */
    boolean isFree(int x, int y) { // работает
        if (board[x][y] == null) return true;
        return false;
    }

    boolean isPossiblePosition(int x, int y) { // работает
        if (x > 9 || x < 0 || y > 9 || y < 0) return false;
        return true;
    }

    boolean setPositionOfDirection(int x, int y, Directions direction, Ship typeShip) { // работает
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
                return true;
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
                return true;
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
                return true;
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
            return true;
            }
        }
        return false;
    }

    protected void isDestroyed(int x, int y) { // нужно не просто удалять координаты, а запоминать чтобы по ним делать вывод попаданий
        String id = board[x][y].getId();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (!isFree(i, j)) {
                    String idCur = board[i][j].getId();
                    if (id.equals(idCur)) {
                        board[i][j].setDestroyed();
                    }
                }
            }
        }
    }

    int shot(int x, int y) {
        if (isPossiblePosition(x, y)) {
            if (isFree(x, y)) {
                return 0; // мимо
            } else {
                for (int i = 0; i < 10; i++) {
                    for (int j = 0; j < 10; j++) {
                        if (x == i && y == j) {
                            int check = board[i][j].setDamage(x, y);
                            if (check == 2) {
                                isDestroyed(x, y);
                                return 2;
                            }
                            if (check == 1) return 1;
                        }
                    }
                }
            }
        }
        return -1; // клетка недопустима
    }
}
