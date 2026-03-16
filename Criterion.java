public class Criterion {

    private String name;
    private double weight;
    private String direction; 
    private double minValue;
    private double maxValue;
    private String unit;
    private double measuredValue;
    private boolean valueSet;

    public Criterion(String name, double weight, String direction,
                     double minValue, double maxValue, String unit) {
        this.name = name;
        this.weight = weight;
        this.direction = direction;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.unit = unit;
        this.valueSet = false;
    }


    public String getName() { return name; }
    public double getWeight() { return weight; }
    public String getDirection() { return direction; }
    public double getMinValue() { return minValue; }
    public double getMaxValue() { return maxValue; }
    public String getUnit() { return unit; }
    public double getMeasuredValue() { return measuredValue; }


    public void setMeasuredValue(double measuredValue) {
        this.measuredValue = measuredValue;
        this.valueSet = true;
    }

   
    public double calculateScore() {
        if (!valueSet) {
            throw new IllegalStateException("Measured value not set for criterion: " + name);
        }

        double range = maxValue - minValue;
        double score;

        if (direction.equalsIgnoreCase("higher")) {
            score = 1 + (measuredValue - minValue) / range * 4;
        } else { 
            score = 5 - (measuredValue - minValue) / range * 4;
        }

        score = Math.max(1.0, Math.min(5.0, score));

        score = Math.round(score * 2) / 2.0;

        return score;
    }

    @Override
    public String toString() {
        String dirLabel = direction.equalsIgnoreCase("higher") ? "Higher is better" : "Lower is better";
        return String.format("%s: %.1f %s -> Score: %.1f (%s)", name, measuredValue, unit, calculateScore(), dirLabel);
    }
}
