public class Lasagna {

    public int expectedMinutesInOven() {
        return 40;
    }

    public int remainingMinutesInOven(int minutesInOven) {
        return expectedMinutesInOven() - minutesInOven;
    }

    public int preparationTimeInMinutes(int nOfLayers){
        return nOfLayers * 2;
    }

    public int totalTimeInMinutes(int nOfLayers, int minutesInOven){
        return preparationTimeInMinutes(nOfLayers) + minutesInOven;
    }
}
