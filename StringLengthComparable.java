// задание 1-3(2)
public class StringLengthComparable implements ComparableX {
    private String text;

    public StringLengthComparable(String text) {
        this.text = text;
    }

    @Override
    public int compare(Object obj) {
        if (!(obj instanceof StringLengthComparable)) {
            throw new IllegalArgumentException("Нужно передать StringLengthComparable!");
        }
        StringLengthComparable other = (StringLengthComparable) obj;
        return Integer.compare(this.text.length(), other.text.length());
    }

    @Override
    public String toString() {
        return "{" + text + "', length=" + text.length() + "}";
    }
}