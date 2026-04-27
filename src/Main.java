public class QuantityMeasurementApp {

    // ---------------- LENGTH (Already from UC8) ----------------
    enum LengthUnit {
        FEET(1.0), INCHES(1.0 / 12), YARDS(3.0), CENTIMETERS(0.0328084);

        private final double factor;
        LengthUnit(double factor) { this.factor = factor; }

        public double toBase(double value) { return value * factor; }
        public double fromBase(double base) { return base / factor; }
    }

    static class QuantityLength {
        double value;
        LengthUnit unit;

        QuantityLength(double value, LengthUnit unit) {
            if (unit == null || !Double.isFinite(value))
                throw new IllegalArgumentException();
            this.value = value;
            this.unit = unit;
        }

        public QuantityLength convertTo(LengthUnit target) {
            double base = unit.toBase(value);
            return new QuantityLength(target.fromBase(base), target);
        }

        public QuantityLength add(QuantityLength other, LengthUnit target) {
            double sum = unit.toBase(value) + other.unit.toBase(other.value);
            return new QuantityLength(target.fromBase(sum), target);
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof QuantityLength)) return false;
            QuantityLength q = (QuantityLength) o;
            return Math.abs(unit.toBase(value) - q.unit.toBase(q.value)) < 1e-6;
        }
    }

    // ---------------- NEW: WEIGHT (UC9) ----------------
    enum WeightUnit {
        KILOGRAM(1.0),
        GRAM(0.001),
        POUND(0.453592);

        private final double factor; // base = KG

        WeightUnit(double factor) {
            this.factor = factor;
        }

        public double toBase(double value) { // to KG
            return value * factor;
        }

        public double fromBase(double base) { // from KG
            return base / factor;
        }
    }

    static class QuantityWeight {
        double value;
        WeightUnit unit;

        QuantityWeight(double value, WeightUnit unit) {
            if (unit == null || !Double.isFinite(value))
                throw new IllegalArgumentException();
            this.value = value;
            this.unit = unit;
        }

        // Convert
        public QuantityWeight convertTo(WeightUnit target) {
            double base = unit.toBase(value);
            return new QuantityWeight(target.fromBase(base), target);
        }

        // Add (default → first unit)
        public QuantityWeight add(QuantityWeight other) {
            return add(other, this.unit);
        }

        // Add (explicit target)
        public QuantityWeight add(QuantityWeight other, WeightUnit target) {
            double sum = unit.toBase(value) + other.unit.toBase(other.value);
            return new QuantityWeight(target.fromBase(sum), target);
        }

        // Equality
        @Override
        public boolean equals(Object o) {
            if (!(o instanceof QuantityWeight)) return false;
            QuantityWeight q = (QuantityWeight) o;
            return Math.abs(unit.toBase(value) - q.unit.toBase(q.value)) < 1e-6;
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        // ✅ Weight Equality
        System.out.println(new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                .equals(new QuantityWeight(1000.0, WeightUnit.GRAM))); // true

        // ✅ Conversion
        System.out.println(new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                .convertTo(WeightUnit.POUND)); // ~2.20462

        // ✅ Addition (default)
        System.out.println(new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                .add(new QuantityWeight(1000.0, WeightUnit.GRAM))); // 2 KG

        // ✅ Addition (target unit)
        System.out.println(new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                .add(new QuantityWeight(1000.0, WeightUnit.GRAM), WeightUnit.GRAM)); // 2000 g

        // ❌ Different categories (length vs weight)
        System.out.println(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                        .equals(new QuantityLength(1.0, LengthUnit.FEET))
        ); // false
    }
}