package airCondition;

public class AirCondition {

    private boolean airCon;
    private int temperature = 16;

    public boolean turnOn() {
        airCon = true;
        return true;
    }

    public boolean turnOff() {
        airCon = false;
        return false;
    }

    public int increaseTemperature() {
        if ((temperature < 30)) temperature +=1;
        return temperature;
    }

    public int decreaseTemperature() {
        if((temperature > 16)) {
            temperature-=1;
        }
        return temperature;
    }


}
