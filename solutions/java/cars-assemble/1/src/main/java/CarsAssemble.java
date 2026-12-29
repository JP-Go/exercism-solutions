public class CarsAssemble {

    private final double CARS_PRODUCED_PER_HOUR = 221.0;

    private double successRate(int speed) {
        if (speed < 0 || speed > 10) {
            throw new IllegalArgumentException("Speed must be between 1 and 10");
        }
        if (speed == 0){
            return 0;
        }
        if (speed < 5) {
            return 1.0;
        } else if (speed < 9) {
            return 0.9;
        } else if (speed < 10) {
            return 0.8;
        }else {
            return 0.77;
        }
    }

    public double productionRatePerHour(int speed) {
        return successRate(speed) * CARS_PRODUCED_PER_HOUR * speed;
    }

    public int workingItemsPerMinute(int speed) {
        return (int) productionRatePerHour(speed) / 60;
    }
}
