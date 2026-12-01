import java.util.UUID;
class Player {
    final String id;
    int countShip = 7;
    int countBoat = 1;
    int countBattleship = 1;
    int countCruiser = 3;
    int countDestroyer = 2;

    Player(){
        this.id = UUID.randomUUID().toString();
    }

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
}
