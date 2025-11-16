// задание 1-3(1)
public class IntComparable implements ComparableX {
    private int value;

    public IntComparable(int value) {
        this.value = value;
    }

    @Override
    public int compare(Object obj) {
        if (!(obj instanceof IntComparable)) {
            throw new IllegalArgumentException("Нужно передать IntComparable!");
        }
        IntComparable other = (IntComparable) obj;
        return Integer.compare(this.value, other.value);
    }

    @Override
    public String toString() {
        return "{" + value + "}";
    }
}