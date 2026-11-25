import java.util.Arrays;
import java.util.UUID;
public class Ship {
    int countCell;
    int[] x;
    int[] y;
    boolean[] damage;
    String id;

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

    protected boolean setDamage(int xCoord, int yCoord) {
        for(int i = 0; i < countCell; i++){
            if(x[i] == xCoord && y[i] == yCoord && damage[i] == false){
                damage[i] = true;
                return true;
            }
        }
        return false;
    }
    int getCountCell(){
        return countCell;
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
    protected void isDestroyed(){
        for(int i = 0 ; i < countCell; i++){
            x[i] = 0;
            y[i] = 0;
            damage[i] = false;
        }
    }
}
