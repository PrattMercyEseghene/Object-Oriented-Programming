package Enum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GeoLocationTest {
    @Test
    public void testThatWhenIEnterBenueItReturnsNORTH_CENTRAL(){
        GeoLocation location = new GeoLocation();
        location.getGeoPoliticalZone("benue");
        assertEquals(GeopoliticalZone.NORTH_CENTRAL, location.getGeoPoliticalZone("benue"));
    }
}
