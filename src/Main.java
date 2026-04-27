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

        // Convert method (UC5 reuse)
        double toBase() {
            return value * unit.getFactor(); // convert to FEET
        }

        static double fromBase(double baseValue, LengthUnit target) {
            return baseValue / target.getFactor();
        }

        // ADD METHOD (UC6)
        QuantityLength add(QuantityLength other) {
            if (other == null) {
                throw new IllegalArgumentException("Null value");
            }

            // convert both to base (FEET)
            double sumInFeet = this.toBase() + other.toBase();

            // convert back to unit of first operand
            double result = fromBase(sumInFeet, this.unit);

            return new QuantityLength(result, this.unit);
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // Main method
    public static void main(String[] args) {

        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCHES);

        System.out.println("1 FEET + 12 INCHES = " + q1.add(q2));

        QuantityLength q3 = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength q4 = new QuantityLength(3.0, LengthUnit.FEET);

        System.out.println("1 YARD + 3 FEET = " + q3.add(q4));

        QuantityLength q5 = new QuantityLength(2.54, LengthUnit.CENTIMETERS);
        QuantityLength q6 = new QuantityLength(1.0, LengthUnit.INCHES);

        System.out.println("2.54 CM + 1 INCH = " + q5.add(q6));

        QuantityLength q7 = new QuantityLength(5.0, LengthUnit.FEET);
        QuantityLength q8 = new QuantityLength(0.0, LengthUnit.INCHES);

        System.out.println("5 FEET + 0 INCH = " + q7.add(q8));
    }
}