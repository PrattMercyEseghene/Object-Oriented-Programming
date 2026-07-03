package airCondition;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AirConditionTest {

    private AirCondition newAirCondition;

    @BeforeEach
    public void setUp(){
        newAirCondition = new AirCondition();
    }

    @Test
    public void testThatIHaveAnAcMyAcIsOff_ITurnItOn_ItIsOn(){
        assertTrue(newAirCondition.turnOn());
    }

    @Test
    public void testThatIHaveAnAcMyAcIsOn_ITurnItOff_ItIs(){
        assertFalse(newAirCondition.turnOff());
    }

    @Test
    public void testThatIHaveAnAcMyAcIsOn_WhenIIncreaseTemperature_TemperatureIsIncreasedBy1(){
        newAirCondition.turnOn();
        assertEquals(17,newAirCondition.increaseTemperature());

    }

    @Test
    public void testThatIHaveAnAcMyAcIsOn_WhenIDecreaseTemperature_TemperatureIsDecreasedBy1(){
        newAirCondition.turnOn();
        assertEquals(15,newAirCondition.decreaseTemperature());

    }
    @Test
    public void testThatIHaveAnAcMyAcIsOn_WhenIIncreaseTemperature30beyond_TemperatureIsStill30(){
        newAirCondition.turnOn();
        for(int count = 16; count<=35;count++) newAirCondition.increaseTemperature();
        assertEquals(30, newAirCondition.increaseTemperature());
    }
    @Test
    public void testThatIHaveAnMyAcIsOn_WhenIDecreaseTemperatureBelow16_TemperatureIsStill16(){
        newAirCondition.turnOn();
        assertEquals(16,newAirCondition.decreaseTemperature());
    }
}
