public class QuantityMeasurementApp {

    // Enum for units
    enum LengthUnit {
        FEET(1.0),
        INCHES(1.0 / 12),
        YARDS(3.0),
        CENTIMETERS(0.0328084);

        private final double factor; // base unit = FEET

        LengthUnit(double factor) {
            this.factor = factor;
        }

        public double getFactor() {
            return factor;
        }
    }

    // Conversion method
    public static double convert(double value, LengthUnit source, LengthUnit target) {

        // Validation
        if (source == null || target == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid value");
        }

        // Convert to base (FEET)
        double valueInFeet = value * source.getFactor();

        // Convert to target
        return valueInFeet / target.getFactor();
    }

    // Main method
    public static void main(String[] args) {

        System.out.println("1 FEET → INCHES = " +
                convert(1.0, LengthUnit.FEET, LengthUnit.INCHES));

        System.out.println("3 YARDS → FEET = " +
                convert(3.0, LengthUnit.YARDS, LengthUnit.FEET));

        System.out.println("36 INCHES → YARDS = " +
                convert(36.0, LengthUnit.INCHES, LengthUnit.YARDS));

        System.out.println("1 CM → INCHES = " +
                convert(1.0, LengthUnit.CENTIMETERS, LengthUnit.INCHES));
    }
}