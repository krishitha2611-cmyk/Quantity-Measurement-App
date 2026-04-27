// Standalone Enum (separate responsibility)
enum LengthUnit {
    FEET(1.0),
    INCHES(1.0 / 12),
    YARDS(3.0),
    CENTIMETERS(0.0328084);

    private final double factor; // base = FEET

    LengthUnit(double factor) {
        this.factor = factor;
    }

    // Convert to base unit (FEET)
    public double toBase(double value) {
        return value * factor;
    }

    // Convert from base unit (FEET)
    public double fromBase(double baseValue) {
        return baseValue / factor;
    }
}

// Quantity class (no conversion logic inside)
class QuantityLength {

    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (unit == null || !Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid input");
        }
        this.value = value;
        this.unit = unit;
    }

    // Convert to another unit
    public QuantityLength convertTo(LengthUnit target) {
        double base = unit.toBase(value);
        double result = target.fromBase(base);
        return new QuantityLength(result, target);
    }

    // Add with target unit (UC7 + UC8)
    public QuantityLength add(QuantityLength other, LengthUnit target) {
        if (other == null || target == null) {
            throw new IllegalArgumentException("Invalid input");
        }

        double sumBase = unit.toBase(value) + other.unit.toBase(other.value);
        double result = target.fromBase(sumBase);

        return new QuantityLength(result, target);
    }

    // Equality check
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof QuantityLength)) return false;

        QuantityLength other = (QuantityLength) obj;

        double thisBase = unit.toBase(value);
        double otherBase = other.unit.toBase(other.value);

        return Math.abs(thisBase - otherBase) < 1e-6;
    }

    @Override
    public String toString() {
        return value + " " + unit;
    }
}

// Main class
public class QuantityMeasurementApp {
    public static void main(String[] args) {

        QuantityLength a = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength b = new QuantityLength(12.0, LengthUnit.INCHES);

        System.out.println("Convert: " + a.convertTo(LengthUnit.INCHES));

        System.out.println("Add (FEET): " + a.add(b, LengthUnit.FEET));
        System.out.println("Add (YARDS): " + a.add(b, LengthUnit.YARDS));

        QuantityLength c = new QuantityLength(36.0, LengthUnit.INCHES);
        QuantityLength d = new QuantityLength(1.0, LengthUnit.YARDS);

        System.out.println("Equals: " + c.equals(d));

        System.out.println("Unit Direct: " +
                LengthUnit.INCHES.toBase(12.0)); // should be 1 FEET
    }
}