package Enum;

public class GeoLocation {
    public GeopoliticalZone getGeoPoliticalZone(String stateName) {
        switch (stateName.trim().toLowerCase()) {
            case "benue":
            case "FCT":
            case "Kogi":
            case "kwara":
            case "Nasarawa":
            case "Niger":
            case "plateau":
                return GeopoliticalZone.NORTH_CENTRAL;

            case "Adamawa":
            case "Bauchi":
            case "Borno":
            case "Gombe":
            case "Taraba":
            case "Yobe":
                return GeopoliticalZone.NORTH_EAST;

            case "Kaduna":
            case "Kastina":
            case "Kano":
            case "Kebbi":
            case "Sokoto":
            case "Jigawa":
            case "Zamfara":
                return GeopoliticalZone.NORTH_WEST;

            case "Abia":
            case "Anambra":
            case "Ebonyi":
            case "Enugu":
            case "imo":
                return GeopoliticalZone.SOUTH_EAST;

            case "Akwa_Ibom":
            case "Bayelsa":
            case "Cross_River":
            case "Delta":
            case "Edo":
            case "Rivers":
                return GeopoliticalZone.SOUTH_SOUTH;

            case "Ekiti":
            case "Lagos":
            case "Osun":
            case "Ondo":
            case "Oyo":
                return GeopoliticalZone.SOUTH_WEST;

        }
        return null;
    }

}