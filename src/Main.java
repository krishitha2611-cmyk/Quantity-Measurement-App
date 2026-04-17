public class QuantityMeasurementApp {

    // Enum with all units (base unit = FEET)
    enum Unit {
        FEET(1.0),
        INCH(1.0 / 12.0),        // 1 inch = 1/12 feet
        YARD(3.0),               // 1 yard = 3 feet
        CM(0.393701 / 12.0);     // 1 cm = 0.393701 inches → convert to feet

        private final double factor;

        Unit(double factor) {
            this.factor = factor;
        }

        public double toFeet(double value) {
            return value * factor;
        }
    }

    // Generic Quantity Class (same as UC3)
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

            double v1 = this.unit.toFeet(this.value);
            double v2 = other.unit.toFeet(other.value);

            return Double.compare(v1, v2) == 0;
        }
    }

    // Main Method
    public static void main(String[] args) {

        // Yard ↔ Feet
        System.out.println(
                new Quantity(1.0, Unit.YARD)
                        .equals(new Quantity(3.0, Unit.FEET))
        );

        // Yard ↔ Inches
        System.out.println(
                new Quantity(1.0, Unit.YARD)
                        .equals(new Quantity(36.0, Unit.INCH))
        );

        // CM ↔ Inches
        System.out.println(
                new Quantity(1.0, Unit.CM)
                        .equals(new Quantity(0.393701, Unit.INCH))
        );

        // Same unit
        System.out.println(
                new Quantity(2.0, Unit.YARD)
                        .equals(new Quantity(2.0, Unit.YARD))
        );
    }
}