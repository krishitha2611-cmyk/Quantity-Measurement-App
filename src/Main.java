public class QuantityMeasurementApp {

    // Enum for units
    enum LengthUnit {
        FEET(1.0),
        INCHES(1.0 / 12),
        YARDS(3.0),
        CENTIMETERS(0.0328084);

        private final double factor; // base = FEET

        LengthUnit(double factor) {
            this.factor = factor;
        }

        public double getFactor() {
            return factor;
        }
    }

    // Quantity class
    static class QuantityLength {
        double value;
        LengthUnit unit;

        QuantityLength(double value, LengthUnit unit) {
            if (unit == null || !Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid input");
            }
            this.value = value;
            this.unit = unit;
        }

        // Convert to base (FEET)
        double toBase() {
            return value * unit.getFactor();
        }

        // Convert from base to target
        static double fromBase(double baseValue, LengthUnit target) {
            return baseValue / target.getFactor();
        }

        // UC6 (default - first operand unit)
        QuantityLength add(QuantityLength other) {
            return add(other, this.unit);
        }

        // UC7 (explicit target unit)
        QuantityLength add(QuantityLength other, LengthUnit targetUnit) {
            if (other == null || targetUnit == null) {
                throw new IllegalArgumentException("Invalid input");
            }

            // Convert both to base
            double sumInFeet = this.toBase() + other.toBase();

            // Convert to target unit
            double result = fromBase(sumInFeet, targetUnit);

            return new QuantityLength(result, targetUnit);
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // Main method
    public static void main(String[] args) {

        QuantityLength a = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength b = new QuantityLength(12.0, LengthUnit.INCHES);

        System.out.println("FEET: " + a.add(b, LengthUnit.FEET));
        System.out.println("INCHES: " + a.add(b, LengthUnit.INCHES));
        System.out.println("YARDS: " + a.add(b, LengthUnit.YARDS));

        QuantityLength c = new QuantityLength(36.0, LengthUnit.INCHES);
        QuantityLength d = new QuantityLength(1.0, LengthUnit.YARDS);

        System.out.println("TO FEET: " + c.add(d, LengthUnit.FEET));

        QuantityLength e = new QuantityLength(5.0, LengthUnit.FEET);
        QuantityLength f = new QuantityLength(0.0, LengthUnit.INCHES);

        System.out.println("ZERO CASE (YARDS): " + e.add(f, LengthUnit.YARDS));

        QuantityLength g = new QuantityLength(5.0, LengthUnit.FEET);
        QuantityLength h = new QuantityLength(-2.0, LengthUnit.FEET);

        System.out.println("NEGATIVE (INCHES): " + g.add(h, LengthUnit.INCHES));
    }
}