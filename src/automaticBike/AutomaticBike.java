package automaticBike;

public class AutomaticBike {

    private boolean power;
    private int speed;

    public void turnOff() {
        power = false;
    }

    public void turnOn() {
        power = true;
    }

    public boolean checkPower() {
        return power;
    }

    public void accelerate() {
        if (speed >=0 && speed <=20) {
            speed = speed + 1;
        }
        else if (speed >= 21 && speed <= 30) {
            speed = speed + 2;
        }
        else if (speed >= 31 && speed <= 40) {
            speed = speed + 3;
        }
        else if (speed >= 41) {
            speed = speed + 4;
        }
    }

    public void deccelerate() {
        if (speed >=0 && speed <=20) {
            speed = speed - 1;
        }
        else if (speed >= 21 && speed <= 30) {
            speed = speed - 2;
        }
        else if (speed >= 31 && speed <= 40) {
            speed = speed - 3;
        }
        else if (speed >= 41) {
            speed = speed - 4;
        }
    }

    public int checkSpeed() {
        return speed;
    }
}
