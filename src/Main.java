public class QuantityMeasurementApp {

    // Enum for Units
    enum Unit {
        FEET(1.0),
        INCH(1.0 / 12.0); // 1 inch = 1/12 feet

        private final double conversionFactor;

        Unit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double toBase(double value) {
            return value * conversionFactor;
        }
    }

    // Generic Quantity Class
    static class Quantity {
        private final double value;
        private final Unit unit;

        public Quantity(double value, Unit unit) {
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Quantity other = (Quantity) obj;

            // Convert both to base unit (feet)
            double thisValue = this.unit.toBase(this.value);
            double otherValue = other.unit.toBase(other.value);

            return Double.compare(thisValue, otherValue) == 0;
        }
    }

    // Main Method
    public static void main(String[] args) {

        // Same unit comparison
        Quantity q1 = new Quantity(1.0, Unit.FEET);
        Quantity q2 = new Quantity(1.0, Unit.FEET);

        System.out.println("Feet Equal? " + q1.equals(q2));

        // Cross unit comparison (12 inches = 1 foot)
        Quantity q3 = new Quantity(12.0, Unit.INCH);
        Quantity q4 = new Quantity(1.0, Unit.FEET);

        System.out.println("Feet & Inches Equal? " + q3.equals(q4));
    }
}