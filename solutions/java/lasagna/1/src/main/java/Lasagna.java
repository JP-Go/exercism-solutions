public class Lasagna {

    private final int EXPECTED_MINUTES_IN_OVEN = 40;
    private final int PREP_TIME_PER_LAYER_IN_MINUTES = 2;

    public int expectedMinutesInOven() {
        return EXPECTED_MINUTES_IN_OVEN;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int minutesInOven) {
        return EXPECTED_MINUTES_IN_OVEN - minutesInOven;
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int nOfLayers){
        return nOfLayers * PREP_TIME_PER_LAYER_IN_MINUTES;
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int nOfLayers, int minutesInOven){
        return preparationTimeInMinutes(nOfLayers) + minutesInOven;
    }
}
