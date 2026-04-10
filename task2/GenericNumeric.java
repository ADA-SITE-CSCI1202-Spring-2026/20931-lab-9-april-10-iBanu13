package task2;

public class GenericNumeric<T extends Number> {
    
    private final T obj;

    public GenericNumeric(T obj) {
        this.obj = obj;
    }

    public double getReciprocal() {
        return 1.0 / obj.doubleValue();
    }

    public double getFractionalPart() {
        return obj.doubleValue() - obj.longValue();
    }

    public boolean absEqual(GenericNumeric<?> other) {
        double v1 = Math.abs(this.obj.doubleValue());
        double v2 = Math.abs(other.obj.doubleValue());
    
        return Math.abs(v1 - v2) < 0.00001;
    }

    @Override
    public String toString() {
        return "" + obj;
    }
}
