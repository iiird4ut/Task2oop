import java.util.Arrays;
import java.util.UUID;
public class Ship {
    int countCell;
    int[] x;
    int[] y;
    boolean[] damage;
    String id;
    boolean destroyed = false;

    protected Ship(int countCell){
        this.countCell = countCell;
        this.id = UUID.randomUUID().toString();
        this.x = new int[countCell];
        this.y = new int[countCell];
        this.damage = new boolean[countCell];
        Arrays.fill(x, -1);
        Arrays.fill(y, -1);
    }

    protected boolean isPossible(int xCoord, int yCoord){
        if(xCoord > -1 && xCoord < 10 && yCoord > -1 && yCoord < 10 ) return true;
        return false;
    }

    protected String getId(){
        return id;
    }

    protected int[][] getXY(){
        int[][] coords = new int[countCell][2];
        for(int i = 0; i < countCell; i++){
            coords[i][0] = x[i];
            coords[i][1] = y[i];
        }
      return coords;
    }

    protected void setX(int xCoord) {
        for (int i = 0; i < countCell; i++) {
            if (x[i] == -1) {
                x[i] = xCoord;
                break;
            }
        }
    }

    protected void setY(int yCoord) {
        for (int i = 0; i < countCell; i++) {
            if (y[i] == -1) {
                y[i] = yCoord;
                break;
            }
        }
    }

    boolean getDestroyed(){
        return destroyed;
    }

    void setDestroyed(){
        destroyed = true;
    }

    int getCountCell(){
        return countCell;
    }

    protected int getCountDamageCell(){
        int count = 0;
        for(int i = 0; i < countCell; i++){
            if(damage[i]){
                count++;
            }
        }
        return count;
    }
    protected void isDestroyed(){
        for(int i = 0 ; i < countCell; i++){
            x[i] = -2; // корабль уничтожен
            y[i] = -2;
            damage[i] = false;
        }
    }

    protected int setDamage(int xCoord, int yCoord) {
        if(isPossible(xCoord, yCoord)){
            for(int i = 0; i < x.length; i++){
                if(xCoord == x[i] && yCoord == y[i] && !damage[i]){
                    damage[i] = true;
                    if(getCountDamageCell() == getCountCell()){
                        return 2; // корабль уничтожен
                    }
                    return 1; // клетка уничтожена
                }
            }
            return 0; // клетка уже уничтожена
        }
        return -1; // клетки не существует
    }

    protected boolean getIsAlive() {
        int count = 0;
        for (int i = 0; i < countCell; i++){
            if(damage[i] == true) count+=1;
            if(count == countCell) return false;
        }
        return true;
    }

    protected boolean getDamaged(int xCoord, int yCoord){
        if(isPossible(xCoord, yCoord)){
            for(int i = 0; i < countCell; i++){
                if(x[i] == xCoord && y[i] == yCoord && damage[i] == true) return true;
            }
        }
        return false;
    }

}
