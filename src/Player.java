import java.util.Arrays;
import java.util.UUID;
class Player {
    final String id;
    int countShip = 7;
    int countBoat = 1;
    int countBattleship = 1;
    int countCruiser = 3;
    int countDestroyer = 2;
    int countDestroyedShip = 0;
    char[][] resultShotPlayer = new char[10][10];

    Player(){
        for(int i = 0; i < 10; i++){
            for(int j = 0; j < 10; j++){
                resultShotPlayer[i][j] = '-';
            }
        }
        this.id = UUID.randomUUID().toString();
    }

    /*Player(){
        this.id = UUID.randomUUID().toString();
    }
*/
    int getCountShip(){
        return countShip;
    }

    int getCountBoat(){
        return countBoat;
    }
    int getCountBattleship(){
        return countBattleship;
    }
    int getCountCruiser(){
        return countCruiser;
    }
    int getCountDestroyer(){
        return countDestroyer;
    }

    void minusCountShip(){
        countShip--;
    }

    void minusCountBoat(){
        countBoat--;
    }
    void minusCountBattleship(){
        countBattleship--;
    }
    void minusCountCruiser(){
        countCruiser--;
    }
    void minusCountDestroyer(){
        countDestroyer--;
    }
    void plusCountDestroyedShip(){
        countDestroyedShip++;
    }

    void printResultShotPlayer(){
        for(int i = 0; i < 10; i++){
            int curIndex = 0;
            for(int j = 0; j < 10; j++){
                System.out.print(resultShotPlayer[i][j] + " ");
                if(curIndex < i){
                    System.out.println("");
                    curIndex++;
                }
            }
        }
    }
}
