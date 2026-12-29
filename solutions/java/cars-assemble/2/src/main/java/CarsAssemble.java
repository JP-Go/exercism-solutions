public class CarsAssemble {

    private final double CARS_PRODUCED_PER_HOUR = 221.0;

    private double successRate(int speed) {
        if (speed == 10) return 0.77;
        if (speed == 9) return 0.8;
        if (speed > 4) return 0.9;
        if (speed > 0) return 1.0;
        return 0;
    }

    public double productionRatePerHour(int speed) {
        return successRate(speed) * CARS_PRODUCED_PER_HOUR * speed;
    }

    public int workingItemsPerMinute(int speed) {
        return (int) productionRatePerHour(speed) / 60;
    }
}
