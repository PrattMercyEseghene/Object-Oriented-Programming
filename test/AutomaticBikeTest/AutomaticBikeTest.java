package AutomaticBikeTest;

import automaticBike.AutomaticBike;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AutomaticBikeTest {

    @Test
    public void testThatIHaveABike_BikeIsOff_ITurnedItOn_ItIsOn(){
        AutomaticBike bike = new AutomaticBike();

        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());
    }
    @Test
    public void testThatIHaveABike_BikeIsOff_ITurnedItOn_ItIsOn_ITurnItOff_ItIsOff(){
        AutomaticBike bike = new AutomaticBike();

        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());

        bike.turnOff();
        assertFalse(bike.checkPower());
    }
    @Test
    public void testThatIHaveABike_BikeIsOff_ITurnItOn_IAccelerateMyBike_ItAccelerate(){
        AutomaticBike bike = new AutomaticBike();
        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());

        bike.accelerate();
        assertEquals(1 , bike.checkSpeed());
    }

    @Test
    public void testThatIHaveABike_BikeIsOff_ITurnItOn_WhenItIsOnGear1_ItAccelerateInIncrementOf1(){
        AutomaticBike bike = new AutomaticBike();
        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());

        bike.accelerate();
        assertEquals(1 , bike.checkSpeed());
    }

    @Test
    public void testThatIHaveABike_BikeIsOff_ITurnItOn_WhenItIsOnGear2_ItAccelerateInIncrementOf2(){
        AutomaticBike bike = new AutomaticBike();
        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());

        for (int count = 0; count < 21; count++) {
            bike.accelerate();
        }

        assertEquals(21 , bike.checkSpeed());

        bike.accelerate();
        assertEquals(23, bike.checkSpeed());
    }

    @Test
    public void testThatIHaveABike_BikeIsOff_ITurnItOn_WhenItIsOnGear3_ItAccelerateInIncrementOf3(){
        AutomaticBike bike = new AutomaticBike();
        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());

        for (int count = 0; count < 26; count++) {
            bike.accelerate();
        }

        assertEquals(31 , bike.checkSpeed());

        bike.accelerate();
        assertEquals(34, bike.checkSpeed());
    }


    @Test
    public void testThatIHaveABike_BikeIsOff_ITurnItOn_WhenItIsOnGear4_ItAccelerateInIncrementOf4(){
        AutomaticBike bike = new AutomaticBike();
        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());

        for (int count = 0; count < 30; count++) {
            bike.accelerate();
        }

        assertEquals(43 , bike.checkSpeed());

        bike.accelerate();
        assertEquals(47, bike.checkSpeed());
    }

    @Test
    public void testThatIHaveABike_BikeIsOff_ITurnItOn_ItIsOn_IAccelerate_ItIsInGear1_IDeccelerateIt_ItDeccelerateInDecrementOf1(){
        AutomaticBike bike = new AutomaticBike();
        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());

        bike.accelerate();
        bike.accelerate();
        assertEquals(2 , bike.checkSpeed());

        bike.deccelerate();
        assertEquals(1 , bike.checkSpeed());
    }


    @Test
    public void testThatIHaveABike_BikeIsOff_ITurnItOn_ItIsOn_IAccelerate_ItIsInGear2_IDeccelerateIt_ItDeccelerateInDecrementOf2(){
        AutomaticBike bike = new AutomaticBike();
        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());

        for (int count = 0; count < 21; count++) {
            bike.accelerate();
        }

        assertEquals(21 , bike.checkSpeed());

        bike.deccelerate();
        assertEquals(19, bike.checkSpeed());
    }@Test
    public void testThatIHaveABike_BikeIsOff_ITurnItOn_IAccelerate_ItIsOnGear3_IDeccelerateIt_ItDeccelerateInDecrementOf3(){
        AutomaticBike bike = new AutomaticBike();
        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());

        for (int count = 0; count < 26; count++) {
            bike.accelerate();
        }

        assertEquals(31 , bike.checkSpeed());

        bike.deccelerate();
        assertEquals(28, bike.checkSpeed());

    }@Test
    public void testThatIHaveABike_BikeIsOff_ITurnItOn_IAccelerate_ItIsOnGear4_IDeccelerateIt_ItDeccelerateInDecrementOf4(){
        AutomaticBike bike = new AutomaticBike();
        assertFalse(bike.checkPower());

        bike.turnOn();
        assertTrue(bike.checkPower());

        for (int count = 0; count < 30; count++) {
            bike.accelerate();
        }

        assertEquals(43 , bike.checkSpeed());

        bike.deccelerate();
        assertEquals(39, bike.checkSpeed());
    }






}
